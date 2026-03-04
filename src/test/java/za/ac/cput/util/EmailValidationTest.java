package za.ac.cput.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import za.ac.cput.domain.Customer;
import za.ac.cput.factory.CustomerFactory;
import static org.junit.jupiter.api.Assertions.*;

class EmailValidationTest {

    @Test
    void requireNotNullOrEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            CustomerFactory.createCustomer("", "tee@gmail.com", 20);
        }, "Should throw exception for empty name");
    }

    @Test
    void requireNotNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            CustomerFactory.createCustomer("Tee", "tee@gmail.com", -5);
        });
    }

    @Test
    void requireNotOver25Characters() {
        String name = "IAmMakingThisNameToBeLongToCauseAnError";
        assertThrows(IllegalArgumentException.class, () -> {
            CustomerFactory.createCustomer(name, "tee@gmail.com", 20);
        });
    }

    @Test
    void doesEmailContainSpecialCharacters() {
        Customer customer = CustomerFactory.createCustomer("Tee", "tee@gmail.com", 20);
        assertNotNull(customer);
        assertTrue(customer.getEmail().contains("@"), "Email should contain @");
    }

    @Test
    void testCreateCustomer_Failure_InvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> {
            CustomerFactory.createCustomer("Tebogo", "23tebogogmail.com", 20);
        });
    }

    @Test
    void AgeIsLessThan18() {
        IllegalArgumentException illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
        });
    }

    @Test
    void emailNotOver25Characters() {}
}