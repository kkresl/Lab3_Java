package eu.jpereira.trainings.designpatterns.creational.builder.json;

import java.util.Iterator;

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
        //Iterator объект, последовательно проходим по элементам коллекции
        //Iterator<SoldItem> тип переменной. Итератор будет перебирать объекты типа SoldItem
        Iterator<SoldItem> it = saleEntry.getSoldItems().iterator();
        //saleEntry.getSoldItems() получаем список проданных товаров
        //iterator получаем итератор этого списка
        while (it.hasNext()) {
            //тип обьекта, название переменной, получает следующий товар из списка
            SoldItem item = it.next();
            reportBody.addContent("{name:\"");
            reportBody.addContent(item.getName());
            reportBody.addContent("\",quantity:");
            //получить количество товара, преобразовать его в текст и добавить этот текст в отчёт
            reportBody.addContent(String.valueOf(item.getQuantity()));
            //item - тип, getQuantity() — метод, который возвращает количество этого товара
            //String.valueOf - метод, который преобразует переданное значение в строку
            reportBody.addContent(",price:");
            reportBody.addContent(String.valueOf(item.getUnitPrice()));
            reportBody.addContent("}");
            if (it.hasNext()) {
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