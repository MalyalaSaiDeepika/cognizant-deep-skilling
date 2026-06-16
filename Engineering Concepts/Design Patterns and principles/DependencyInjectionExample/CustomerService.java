public class CustomerService {

    private CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public void displayCustomer(int id) {
        System.out.println("Customer Details: " + repo.findCustomerById(id));
    }
}