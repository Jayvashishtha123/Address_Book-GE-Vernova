package UC05;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {

    private final List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact added successfully.");
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Address Book is empty.");
            return;
        }
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }
}
