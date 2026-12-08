package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;

public class HTMLReportBody implements ReportBody {

	private final StringBuffer delegate = new StringBuffer();

	//метод возвращает содержимое нашего отчёта
	//получаем обычную строку, а не сам обьект
	@Override
	public Object getAsString() {
		return this.delegate .toString();
	}

	//добавляем текст в конец
	public void putContent(Object content) {
		this.delegate.append(content);
	}

}
