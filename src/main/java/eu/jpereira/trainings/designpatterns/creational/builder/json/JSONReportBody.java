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
package eu.jpereira.trainings.designpatterns.creational.builder.json;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;


// implements класс реализует интерфейс ReportBody
public class JSONReportBody implements ReportBody{

	//StringBuilder — класс, предназначенный для создания и изменения строк
	//final ссылку на другой объект нельзя будет присвоить этому полю повторно
	private final StringBuilder stringBuilder = new StringBuilder();

	//метод возвращает содержимое нашего отчёта
	//получаем обычную строку, а не сам обьект
	@Override
	public Object getAsString() {
		return this.stringBuilder.toString();
	}

	//добавляем текст в конец
	public void addContent(String content) {
		stringBuilder.append(content);
		
	}

}
