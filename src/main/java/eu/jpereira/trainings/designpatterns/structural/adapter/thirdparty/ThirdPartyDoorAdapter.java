package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.CodeMismatchException;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.IncorrectDoorCodeException;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;

import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotUnlockDoorException;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeStateOfLockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor;

import java.util.Objects;


public class ThirdPartyDoorAdapter extends ThirdPartyDoor implements Door {

    @Override
    public void open(String code) throws IncorrectDoorCodeException {
        try {
            unlock(code);
            //Пробуем разблокировать дверь, передав туда полученный code
            setState(DoorState.OPEN);
            //Если разблокировка прошла успешно, меняем состояние двери на открытое
        } catch (CannotUnlockDoorException | CannotChangeStateOfLockedDoor e) {
            throw new IncorrectDoorCodeException(e);
        }
    }
    @Override
    public void close(){
        if(getLockStatus() == LockStatus.UNLOCKED){
            try{
                //Переводим дверь в закрытое состояние
                setState(DoorState.CLOSED);
                //ставим дверь на замок
                lock();
            }
            catch (CannotChangeStateOfLockedDoor e) {
                throw new IllegalStateException(e);
            }
        }
    }

    @Override
    public boolean isOpen() {
        return getState() == DoorState.OPEN;
        // getState() - текущее состояние двери
    }

    @Override
    public void changeCode(String oldCode, String newCode, String newCodeConfirmation)
            throws IncorrectDoorCodeException, CodeMismatchException {

        // Убедиться, что newCode и newCodeConfirmation совпадают
        if (!Objects.equals(newCode, newCodeConfirmation)) {
            //Objects.equals сначала проверяется, являются ли оба сравниваемых объекта равными null
            //вызывается .equals()для первого объекта, передавая второй объект в качестве аргумента
            throw new CodeMismatchException();

        }

        // убеждаемся что oldCode открывает дверь
        try {
            unlock(oldCode);

        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException(e);
        }


        // Запираем дверь и сохраняем новый код
        try{
            setNewLockCode(newCode);
            lock();
        } catch (CannotChangeCodeForUnlockedDoor e) {
            throw new IllegalStateException(e);
        }


    }

    @Override
    public boolean testCode(String code) {
        boolean wasLocked = getLockStatus() == LockStatus.LOCKED;

        try{
            unlock(code);

            // заблокируем дверь, если она изначально была заблокирована
            if (wasLocked){
                lock();
            }

            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }


}
