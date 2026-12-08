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
package eu.jpereira.trainings.designpatterns.creational.factorymethod;

//общая заготовка для отчётов: хранит текст отчёта, отдаёт его наружу и даёт
// наследникам защищённый способ записать контент, чтобы не дублировать этот
// код в каждом формате
public abstract class AbstractReport implements Report {

	private String reportContent;

	@Override
	public String getReportContent() {
		return reportContent;
	}

	protected void setReportContent(String content) {
		this.reportContent = content;
	}
}