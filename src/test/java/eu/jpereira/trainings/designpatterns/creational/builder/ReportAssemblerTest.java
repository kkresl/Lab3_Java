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
package eu.jpereira.trainings.designpatterns.creational.builder;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Customer;
import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

import eu.jpereira.trainings.designpatterns.creational.builder.json.JSONReportBuilder;
import eu.jpereira.trainings.designpatterns.creational.builder.xml.XMLReportBuilder;

/**
 * @author jpereira
 * 
 */
public class ReportAssemblerTest {

	@Test
	public void testAssembleJSONReportBody() {
		// Создаём сборщик с JSON-строителем
		ReportAssembler assembler = new ReportAssembler(new JSONReportBuilder());
		// Передаём тестовые данные о продаже
		assembler.setSaleEntry(createDummySaleEntry());
		// Запускаем сборку и получаем готовый отчёт
		Report report = assembler.getReport();

		String expected = "sale:{customer:{name:\"Bob\",phone:\"1232232\"},items:[{name:\"Computer\",quantity:2,price:99.9},{name:\"Printer\",quantity:1,price:79.8}]}";
		// Сравниваем ожидаемую строку с фактическим результатом
		assertEquals(expected, report.getAsString());
	}

	@Test
	public void testAssembleXMLReportBody() {

		ReportAssembler assembler = new ReportAssembler(new XMLReportBuilder());
		assembler.setSaleEntry(createDummySaleEntry());
		Report report = assembler.getReport();

		String expected = "<sale><customer><name>Bob</name><phone>1232232</phone></customer><items><item><name>Computer</name><quantity>2</quantity><price>99.9</price></item><item><name>Printer</name><quantity>1</quantity><price>79.8</price></item></items></sale>";

		assertEquals(expected, report.getAsString());

	}
	
	@Test
	public void testAssembleHTMLReportBody() {

		ReportAssembler assembler = new ReportAssembler(new HTMLReportBuilder());
		assembler.setSaleEntry(createDummySaleEntry());
		Report report = assembler.getReport();

		String expected = "<span class=\"customerName\">Bob</span><span class=\"customerPhone\">1232232</span><items><item><name>Computer</name><quantity>2</quantity><price>99.9</price></item><item><name>Printer</name><quantity>1</quantity><price>79.8</price></item></items>";

		assertEquals(expected, report.getAsString());

	}

	/**
	 * @return
	 */
	// Создаёт тестовую продажу с покупателем Bob и двумя товарами
	private SaleEntry createDummySaleEntry() {

		SaleEntry saleEntry = new SaleEntry();
		saleEntry.setCustomer(new Customer("Bob", "1232232"));
		saleEntry.addSoldItem(new SoldItem("Computer", 2, 99.9));
		saleEntry.addSoldItem(new SoldItem("Printer", 1, 79.8));

		return saleEntry;
	}

}
//cd C:\L3.3\javatrainings\designpatterns\trunk\builder
//mvn test-compile
//mvn test -Dtest=ReportAssemblerTest
