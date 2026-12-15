package org.example;

public class Main {

    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();

        boolean added1 = contactBook.addContact(
                new Contact("+380501112233", "Олена Головач", "olenagolovach@gmail.com")
        );
        boolean added2 = contactBook.addContact(
                new Contact("+380674445566", "Матильда Немита", "matylda234@gmail.com")
        );
        boolean added3 = contactBook.addContact(
                new Contact("+380501112413", "Начальник(гад)", "NikitaLarson@gmail.com")
        );
        boolean added4 = contactBook.addContact(
                new Contact("+380501112243", "Жена", "BrawlStarsTop4435@gmail.com")
        );
        boolean added5 = contactBook.addContact(
                new Contact("+380501282243", "Катя подшипники", "jrufer374@gmail.com")
        );
        boolean added6 = contactBook.addContact(
                new Contact("+380406712243", "Любимый друг", "imGay473@gmail.com")
        );
        boolean added7 = contactBook.addContact(
                new Contact("+380406712243", "Тещя", "strekosenkoLuda666@gmail.com")
        );


        System.out.println("Added Олена: " + added1);
        System.out.println("Added Матильда: " + added2);
        System.out.println("Added Начальник: " + added3);
        System.out.println("Added Жена: " + added4);
        System.out.println("Added Катя: " + added5);
        System.out.println("Added Любимый: " + added6);
        System.out.println("Added Тещя: " + added7);


        System.out.println();

        contactBook.printAllContacts();
        System.out.println();

        String searchPhone = "+380674445566";
        Contact found = contactBook.findContactByPhone(searchPhone);
        System.out.println("Search result for " + searchPhone + ": " + found);
        System.out.println();

        Contact removed = contactBook.removeContact("+380501112233");
        System.out.println("Removed contact: " + removed);
        System.out.println();

        contactBook.printAllContacts();
    }
}