package za.ac.cput.domain;

public class Customer {
    private String Name;
    private String email;
    private int age;

    public Customer(Builder builder) {
        this.Name = builder.Name;
        this.email = builder.email;
        this.age = builder.age;
    }

    public String getEmail() {
        return email;
    }

    public static class Builder{
        private String Name;
        private String email;
        private int age;


        public Builder setName(String name) {
            Name = name;
            return this;
        }
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Customer Build(){
            return new Customer(this);
        }

    }
        @Override
    public String toString() {
        return "Customer{" +
                "Name='" + Name + '\'' +
                ", email='" + email + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}
