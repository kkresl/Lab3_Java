package eu.jpereira.trainings.designpatterns.structural.facade.facade;

import static org.mockito.Mockito.*;

import org.junit.Test;

import eu.jpereira.trainings.designpatterns.structural.facade.BookstoreFacade;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Book;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Customer;
import eu.jpereira.trainings.designpatterns.structural.facade.model.DispatchReceipt;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Order;

public class BookStoreFacadeTest extends AbstractClientTest {

	@Test
	public void testPlaceOrder() {
		String isbn = "123";
		String customerId = "wall-e";
		Book dummyBook = new Book(isbn);
		Customer dummyCustomer = new Customer(customerId);
		Order dummyOrder = new Order();
		DispatchReceipt dummyDispatchReceipt = new DispatchReceipt();

		BookstoreFacade facade = createFacade();

		when(bookService.findBookByISBN(isbn)).thenReturn(dummyBook);
		when(customerService.findCustomerById(customerId)).thenReturn(dummyCustomer);
		when(orderingService.createOrder(dummyCustomer, dummyBook)).thenReturn(dummyOrder);
		when(warehouseService.dispatch(dummyOrder)).thenReturn(dummyDispatchReceipt);

		facade.placeOrder(customerId, isbn);

		verify(warehouseService).dispatch(dummyOrder);
		verify(customerNotificationService).notifyClient(dummyDispatchReceipt);
	}

	@Override
	protected BookstoreFacade createFacade() {
		DefaultBookstoreFacade facade = new DefaultBookstoreFacade();
		facade.setCustomerService(customerService);
		facade.setBookService(bookService);
		facade.setOrderingService(orderingService);
		facade.setWarehouseService(warehouseService);
		facade.setCustomerNotificationService(customerNotificationService);
		return facade;
	}
}

//mvn test-compile
//mvn test -Dtest=BookStoreFacadeTest
//mvn test -Dtest=BookStoreFacadeTest -DargLine="--add-opens java.base/java.lang=ALL-UNNAMED"
