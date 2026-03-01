package za.ac.cput.util;

import org.junit.jupiter.api.Test;
import za.ac.cput.domain.Customer;
import za.ac.cput.factory.CustomerFactory;

class EmailValidationTest {

    @Test
    void requireNotNullOrEmpty() {
    }

    @Test
    void requireNotNegative() {
    }

    @Test
    void requireNotOver25Characters() {
    }

    @Test
    void doesEmailContainSpecialCharacters() {
        Customer customer = CustomerFactory.createCustomer("Tee", "tee@gmail.com", 20);
        assertTrue(customer.getEmail().contains("@"), "Email should contain @");
    }
}