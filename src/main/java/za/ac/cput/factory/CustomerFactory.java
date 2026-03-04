package za.ac.cput.factory;

import za.ac.cput.domain.Customer;
import za.ac.cput.util.EmailValidation;
import za.ac.cput.util.EmailValidator;

public class CustomerFactory {

    public static Customer createCustomer(String name, String email, int age) {
        EmailValidation.requireNotNullOrEmpty(name, "Name");
        EmailValidation.requireNotNullOrEmpty(email, "Email");
        EmailValidation.requireNotNegative(age, "Age");

        if(name.length() > 25) throw new IllegalArgumentException("Name is over 25 characters");
        if(email.length() > 25) throw new IllegalArgumentException("Email is over 25 characters");

        EmailValidator.validate(email);

        return new Customer.Builder()
                .setName(name)
                .setEmail(email)
                .setAge(age)
                .Build();
    }
}
