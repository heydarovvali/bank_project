package bank_application_demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankService {
    private final Map<Integer,Customer> customers = new HashMap<>();
    private int customerIdCounter = 1;

    public Customer registerCustomer(String name) {
        Customer customer = new Customer(customerIdCounter++,name);
        customers.put(customer.getId(), customer);
        return customer;
    }
    public Customer getCustomer(int id) {
        return customers.get(id);
    }
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    public boolean transfer(int fromId, int toId, double amount) {
        Customer from = customers.get(fromId);
        Customer to = customers.get(toId);
        if (from!=null && to != null && from.withdraw(amount)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }
}
