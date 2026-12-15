package org.example;

import java.util.HashMap;
import java.util.Map;

public class ContactBook {

    private final Map<String, Contact> contacts = new HashMap<>();

    public boolean addContact(Contact contact) {
        if (contact == null || contact.getPhoneNumber() == null || contact.getPhoneNumber().isBlank()) {
            return false;
        }
        if (contacts.containsKey(contact.getPhoneNumber())) {
            return false;
        }
        contacts.put(contact.getPhoneNumber(), contact);
        return true;
    }

    public Contact removeContact(String phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        return contacts.remove(phoneNumber);
    }

    public Contact findContactByPhone(String phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        return contacts.get(phoneNumber);
    }

    public void printAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Contact book is empty.");
            return;
        }
        System.out.println("All contacts (" + contacts.size() + "):");
        for (Contact contact : contacts.values()) {
            System.out.println("  - " + contact);
        }
    }
}