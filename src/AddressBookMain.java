import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        AddressBook addressBook = new AddressBook();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Address: ");
                    String address = scanner.nextLine();

                    System.out.print("City: ");
                    String city = scanner.nextLine();

                    System.out.print("State: ");
                    String state = scanner.nextLine();

                    System.out.print("Zip: ");
                    String zip = scanner.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    Contact contact = new Contact(
                            firstName, lastName, address,
                            city, state, zip, phone, email
                    );

                    addressBook.addContact(contact);
                    break;

                case 2:
                    System.out.print("Enter First Name to Edit: ");
                    String editName = scanner.nextLine();

                    System.out.print("New Address: ");
                    address = scanner.nextLine();

                    System.out.print("New City: ");
                    city = scanner.nextLine();

                    System.out.print("New State: ");
                    state = scanner.nextLine();

                    System.out.print("New Zip: ");
                    zip = scanner.nextLine();

                    System.out.print("New Phone: ");
                    phone = scanner.nextLine();

                    System.out.print("New Email: ");
                    email = scanner.nextLine();

                    Contact updated = new Contact(
                            editName, "", address, city,
                            state, zip, phone, email
                    );

                    if (!addressBook.editContact(editName, updated)) {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter First Name to Delete: ");
                    String deleteName = scanner.nextLine();

                    if (!addressBook.deleteContact(deleteName)) {
                        System.out.println("Contact not found.");
                    } else {
                        System.out.println("Contact deleted.");
                    }
                    break;

                case 4:
                    addressBook.displayContacts();
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
