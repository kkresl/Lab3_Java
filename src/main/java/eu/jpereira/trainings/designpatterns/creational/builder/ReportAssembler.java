package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

public class ReportAssembler {

	private SaleEntry saleEntry;
	private final ReportBuilder builder;

	public ReportAssembler(ReportBuilder builder) {
		this.builder = builder;
	}

	public void setSaleEntry(SaleEntry saleEntry) {
		this.saleEntry = saleEntry;
	}

	public Report getReport() {
		builder.buildCustomerInformation(saleEntry);
		builder.buildItems(saleEntry);
		return builder.getReport();
	}
}