package za.ac.cput.factory;
import za.ac.cput.domain.Customer;
import za.ac.cput.util.EmailValidation;

    public class CustomerFactory {

        public static Customer createCustomer(String name, String email, int age) {
            EmailValidation.requireNotNullOrEmpty(name, "Name");
            EmailValidation.requireNotNullOrEmpty(email,  "Email");
            EmailValidation.requireNotNegative(age, "Age");
            return new Customer.Builder()
                    .setName(name)
                    .setEmail(email)
                    .setAge(age)
                    .Build();
        }
    }
}
