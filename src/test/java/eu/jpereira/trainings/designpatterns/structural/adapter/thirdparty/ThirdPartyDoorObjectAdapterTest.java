/**
 * Copyright 2011 Joao Miguel Pereira
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.DoorTest;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.SimpleDoor;

import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.ThirdPartyDoorObjectAdapter;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.ThirdPartyDoorAdapter;


/**
 * @author windows
 *
 */
public class ThirdPartyDoorObjectAdapterTest extends DoorTest{
	// extends DoorTest получает методы и тесты родительского класса DoorTest
	//Я собираюсь переопределить метод, который уже существует в родительском классе
	@Override
	protected Door createDoorUnderTest() {
		return new ThirdPartyDoorObjectAdapter();
	}
	//protected — модификатор доступа
	// Door — это тип возвращаемого значения метода (интерфейс)

	@Override
	protected String getDefaultDoorCode() {
		return ThirdPartyDoor.DEFAULT_CODE;
	}
}


//mvn test-compile
//mvn test -Dtest=ThirdPartyDoorObjectAdapterTest