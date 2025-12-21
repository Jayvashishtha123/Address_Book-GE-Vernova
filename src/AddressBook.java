import java.util.ArrayList;
import java.util.List;

public class AddressBook {

    private final List<Contact> contacts = new ArrayList<>();

    // UC-1: Add Contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact added successfully.");
    }

    // UC-2: Edit Contact by First Name
    public boolean editContact(String firstName, Contact updatedContact) {
        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                contact.updateDetails(
                        updatedContact.toString(),
                        "", "", "", "", ""
                );
                return true;
            }
        }
        return false;
    }

    // UC-3: Delete Contact by First Name
    public boolean deleteContact(String firstName) {
        return contacts.removeIf(
                contact -> contact.getFirstName().equalsIgnoreCase(firstName)
        );
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        contacts.forEach(System.out::println);
    }
}
