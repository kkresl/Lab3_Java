package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import java.util.Objects;

import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.CodeMismatchException;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.IncorrectDoorCodeException;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeStateOfLockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotUnlockDoorException;

//класс реализует интерфейс Door (обязан реализовать все методы в Door)
public class ThirdPartyDoorObjectAdapter implements Door {

    private final ThirdPartyDoor thirdPartyDoor;
    //final переменной thirdPartyDoor нельзя присвоить другую ссылку после первоначального присваивания

    //записываем в переменную ссылку на дверь
    public ThirdPartyDoorObjectAdapter() {
        this.thirdPartyDoor = new ThirdPartyDoor();
    }

    @Override
    public void open(String code) throws IncorrectDoorCodeException {
        try {
            // пробуем разблокировать дверь
            thirdPartyDoor.unlock(code);
            // Меняет состояние двери на OPEN
            thirdPartyDoor.setState(ThirdPartyDoor.DoorState.OPEN);
            //DoorState — это enum, объявленный внутри класса ThirdPartyDoor
            // enum специальный тип данных (close, open)
        } catch (CannotUnlockDoorException | CannotChangeStateOfLockedDoor e) {
            throw new IncorrectDoorCodeException(e);
        }
    }

    @Override
    public void close() {
        // проверяем разблокирован ли замок
        if (thirdPartyDoor.getLockStatus() == ThirdPartyDoor.LockStatus.UNLOCKED) {
            try {
                // меняем состояние двери на закрытое
                thirdPartyDoor.setState(ThirdPartyDoor.DoorState.CLOSED);
                // блокируем дверь
                thirdPartyDoor.lock();
            } catch (CannotChangeStateOfLockedDoor e) {
                throw new IllegalStateException(e);
            }
        }
    }

    @Override
    public boolean isOpen() {
        return thirdPartyDoor.getState() == ThirdPartyDoor.DoorState.OPEN;
    }

    @Override
    public void changeCode(String oldCode, String newCode, String newCodeConfirmation)
            throws IncorrectDoorCodeException, CodeMismatchException {
        if (!Objects.equals(newCode, newCodeConfirmation)) {
            throw new CodeMismatchException();
            //проверяем совпадение кодов
        }

        try {
            //проверяем, открывает ли старый код нашу дверь
            thirdPartyDoor.unlock(oldCode);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException(e);
        }

        try {
            //устанавливаем новый код
            thirdPartyDoor.setNewLockCode(newCode);
            // блокируем замок
            thirdPartyDoor.lock();
        } catch (CannotChangeCodeForUnlockedDoor e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean testCode(String code) {
        boolean wasLocked = thirdPartyDoor.getLockStatus() == ThirdPartyDoor.LockStatus.LOCKED;

        try {
            //проверяем открывает ли код нашу дверь
            thirdPartyDoor.unlock(code);
            if (wasLocked) {
                //если дверь была закрыта, возвращаем в изначальное состояние
                thirdPartyDoor.lock();
            }
            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }
}