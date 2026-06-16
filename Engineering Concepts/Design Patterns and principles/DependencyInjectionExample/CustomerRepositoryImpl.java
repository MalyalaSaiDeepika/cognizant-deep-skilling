public class CustomerRepositoryImpl implements CustomerRepository {

    @Override
    public String findCustomerById(int id) {

        if (id == 101) {
            return "Deepika - Premium Customer";
        } else if (id == 102) {
            return "Rahul - Regular Customer";
        } else {
            return "Customer Not Found";
        }
    }
}