package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

//управляет процессом создания отчёта, но не занимается непосредственно его формированием
public class ReportAssembler {

	//храниться информация о продаже
	private SaleEntry saleEntry;
	private final ReportBuilder builder;

	public ReportAssembler(ReportBuilder builder) {
		this.builder = builder;
	}

	//метод устанавливает информацию о продаже, на основе которой будет создан отчёт
	public void setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
	}

	public Report getReport() {
		builder.buildCustomerInformation(saleEntry);
		builder.buildItems(saleEntry);
		return builder.getReport();
	}
}