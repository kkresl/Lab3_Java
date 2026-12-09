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
package eu.jpereira.trainings.designpatterns.behavioral.state.appliance.state;

//исходное состояние ON
public class OnState implements ApplianceStateBehavior {


	@Override
	public ApplianceState getState() {
		return ApplianceState.ON;
		//return the correnponding state enum. This represents the ON State, so return ApplianceState.ON;
	}


	@Override
	public ApplianceStateBehavior start() {
		//Это означает, что если прибор включён и мы вызываем start(), он переходит из состояния ON в STARTED
		return ApplianceState.STARTED.getStateBehavior();
		
	}


	@Override
	public ApplianceStateBehavior stop() {
		//Can't stop from ON state
		return this;
	}

	@Override
	public ApplianceStateBehavior turnOn() {
		//Already on
		return this;
	}


	@Override
	public ApplianceStateBehavior turnOff() {
		//Go Off
		return ApplianceState.OFF.getStateBehavior();
	}

}
