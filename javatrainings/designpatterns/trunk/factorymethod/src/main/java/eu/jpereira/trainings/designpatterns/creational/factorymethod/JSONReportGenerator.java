package eu.jpereira.trainings.designpatterns.creational.factorymethod;

//конкретный генератор: создаёт и возвращает именно объект JSONReport
public class JSONReportGenerator extends ReportGenerator {

    @Override
    protected Report createReport() {
        return new JSONReport();
    }
}