public class DependencyInjectionTest {

    public static void main(String[] args) {

        CustomerRepository repo = new CustomerRepositoryImpl();
        CustomerService service = new CustomerService(repo);

        service.displayCustomer(101);
        service.displayCustomer(102);
        service.displayCustomer(999);
    }
}