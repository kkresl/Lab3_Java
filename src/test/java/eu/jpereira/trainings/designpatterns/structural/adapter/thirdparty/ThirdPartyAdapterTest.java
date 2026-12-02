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

import static org.junit.Assert.*;
import eu.jpereira.trainings.designpatterns.structural.adapter.DoorTest;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.SimpleDoor;

import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.ThirdPartyDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.ThirdPartyDoorAdapter;

/**
 * @author windows
 * 
 */
public class ThirdPartyAdapterTest extends DoorTest {


	@Override
	protected Door createDoorUnderTest() {
		return new ThirdPartyDoorAdapter();
		// тесты проверяли именно нашу новую реализацию - адаптер ThirdPartyDoorAdaper, а не какую-то другую дверь
		// Метод должен вернуть объект типа Door, но мы возвращаем не его
		// Потому что наш адаптер реализует интерфейс Door
	}

	@Override
	protected String getDefaultDoorCode() {
		return ThirdPartyDoor.DEFAULT_CODE;
		//Получаем стандартный код двери из стороннего класса
	}

}

//mvn test-compile
//mvn test -Dtest=ThirdPartyAdapterTest
