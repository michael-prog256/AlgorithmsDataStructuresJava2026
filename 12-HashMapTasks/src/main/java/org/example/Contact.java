package org.example;
import java.util.Objects;

public class Contact {

    private final String phoneNumber;
    private String name;
    private String email;

    public Contact(String phoneNumber, String name, String email) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return "Contact{"
                + "phoneNumber='" + phoneNumber + '\''
                + ", name='" + name + '\''
                + ", email='" + email + '\''
                + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Contact other)) {
            return false;
        }
        return Objects.equals(phoneNumber, other.phoneNumber);
    }

    public int hashCode() {
        return Objects.hash(phoneNumber);
    }
}