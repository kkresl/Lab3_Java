package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

public interface ReportBuilder {
    void buildCustomerInformation(SaleEntry saleEntry);
    void buildItems(SaleEntry saleEntry);
    Report getReport();
}