package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

//задает порядок сборки отчета
public class ReportAssembler {

	// Данные о продаже, по которым строитель формирует отчёт
	private SaleEntry saleEntry;
	// Конкретный строитель отчёта; ссылка неизменна после создания сборщика
	private final ReportBuilder builder;

	// Принимает готовый строител (XMLReportBuilder..)
	public ReportAssembler(ReportBuilder builder) {
		this.builder = builder;
	}

	// Задаёт данные о продаже перед запуском сборки отчёта
	public void setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
	}

	// Запускает пошаговую сборку отчёта и возвращает готовый объект Report
	public Report getReport() {
		// Сначала добавляем блок с информацией о покупателе
		builder.buildCustomerInformation(saleEntry);
		// Затем формируем список проданных товаров
		builder.buildItems(saleEntry);
		// Получаем и возвращаем итоговый отчёт
		return builder.getReport();
	}
}