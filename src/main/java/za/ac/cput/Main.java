package za.ac.cput;

import za.ac.cput.domain.Customer;
import za.ac.cput.factory.CustomerFactory;

public class Main {
    public static void main(String[] args) {
        Customer customer = CustomerFactory.createCustomer("Tee", "tee12345@gmail.com", 18);
        System.out.println(customer);
    }
}
