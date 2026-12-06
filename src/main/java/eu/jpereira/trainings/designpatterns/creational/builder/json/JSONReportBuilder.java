package eu.jpereira.trainings.designpatterns.creational.builder.json;

import java.util.Iterator;
import java.util.List;

import eu.jpereira.trainings.designpatterns.creational.builder.ReportBuilder;
import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

//берёт информацию о продаже (SaleEntry) и постепенно превращает её в текстовый отчёт

public class JSONReportBuilder implements ReportBuilder {
    //ссылку на другой объект нельзя будет присвоить этому полю повторно
    //JSONReportBody - тип обьекта
    private final JSONReportBody reportBody = new JSONReportBody();

    //добавить в отчёт информацию о покупателе
    @Override
    public void buildCustomerInformation(SaleEntry saleEntry) {
        reportBody.addContent("sale:{customer:{");
        reportBody.addContent("name:\"");
        //обращаемся к объекту продажи --> получаем объект покупателя-->получаем имя покупателя
        reportBody.addContent(saleEntry.getCustomer().getName());
        reportBody.addContent("\",phone:\"");
        //обращаемся к объекту продажи --> получаем объект покупателя-->получаем номер телефона
        reportBody.addContent(saleEntry.getCustomer().getPhone());
        reportBody.addContent("\"}");
    }


    //формируем список товаров, которые были проданы
    @Override
    public void buildItems(SaleEntry saleEntry) {
        reportBody.addContent(",items:[");
        List<SoldItem> items = saleEntry.getSoldItems();
        for (int i = 0; i < items.size(); i++) {
            SoldItem item = items.get(i);
            reportBody.addContent("{name:\"");
            reportBody.addContent(item.getName());
            reportBody.addContent("\",quantity:");
            //получить количество товара, преобразовать его в текст и добавить этот текст в отчёт
            //item - тип, getQuantity() — метод, который возвращает количество этого товара
            //String.valueOf - метод, который преобразует переданное значение в строку
            reportBody.addContent(String.valueOf(item.getQuantity()));
            reportBody.addContent(",price:");
            reportBody.addContent(String.valueOf(item.getUnitPrice()));
            reportBody.addContent("}");
            if (i < items.size() - 1) {
                reportBody.addContent(",");
            }
        }
        reportBody.addContent("]}");
    }



    //собрать готовый отчёт и вернуть его тому, кто вызвал метод
    @Override
    public Report getReport() {
        Report report = new Report();
        //вызывается метод setReportBody() у объекта report
        report.setReportBody(reportBody);
        return report;
    }
}