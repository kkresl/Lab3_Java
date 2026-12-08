package eu.jpereira.trainings.designpatterns.creational.builder.xml;

import java.util.List;

import eu.jpereira.trainings.designpatterns.creational.builder.ReportBuilder;
import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

public class XMLReportBuilder implements ReportBuilder {
    private final XMLReportBody reportBody = new XMLReportBody();

    // добавляем информацию о покупателе
    @Override
    public void buildCustomerInformation(SaleEntry saleEntry) {
        reportBody.putContent("<sale><customer><name>");
        reportBody.putContent(saleEntry.getCustomer().getName());
        reportBody.putContent("</name><phone>");
        reportBody.putContent(saleEntry.getCustomer().getPhone());
        reportBody.putContent("</phone></customer>");
    }


    //формируем список товаров, которые были проданы
    @Override
    public void buildItems(SaleEntry saleEntry) {
        reportBody.putContent("<items>");
        List<SoldItem> items = saleEntry.getSoldItems();
        for (int i = 0; i < items.size(); i++) {
            SoldItem item = items.get(i);
            reportBody.putContent("<item><name>");
            reportBody.putContent(item.getName());
            reportBody.putContent("</name><quantity>");
            //получить количество товара, преобразовать его в текст и добавить этот текст в отчёт
            //item - тип, getQuantity() — метод, который возвращает количество этого товара
            //String.valueOf - метод, который преобразует переданное значение в строку
            reportBody.putContent(String.valueOf(item.getQuantity()));
            reportBody.putContent("</quantity><price>");
            reportBody.putContent(String.valueOf(item.getUnitPrice()));
            reportBody.putContent("</price></item>");

        }
        reportBody.putContent("</items></sale>");

    }

    //создаем отчет
    @Override
    public Report getReport() {
        Report report = new Report();
        report.setReportBody(reportBody); //кладёт внутрь него заполненный (XMLReportBody), в котором уже лежит собранный XML-текст
        return report;
    }
}