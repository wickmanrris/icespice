package Bank;
import java.util.ArrayList;

public class Bank {

    private String bankID;
    private String name;
    private String address;

    private ArrayList<Customer> customers =
            new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public Customer getCustomer(String id) {

        for(Customer c : customers) {
            if(String.valueOf(c.getCustomerID())
                    .equals(id))
                return c;
        }

        return null;
    }
}