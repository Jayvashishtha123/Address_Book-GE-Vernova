
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Contact> contacts = new ArrayList<>();

        contacts.add(new Contact("John", "Doe", "Street 1", "New York",
                "NY", "9876543210", "john@gmail.com", 10001));
        contacts.add(new Contact("Jane", "Smith", "Street 2", "Chicago",
                "IL", "8765432109", "jane@gmail.com", 60601));
        contacts.add(new Contact("Mike", "Brown", "Street 3", "Dallas",
                "TX", "7654321098", "mike@gmail.com", 75201));

        String filePath = "/Users/jayvardhanvashishtha/IdeaProjects/Address_Book/src/Address";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Contact c : contacts) {
                bw.write(c.toString());
                bw.newLine();
                System.out.println(c);
            }
            System.out.println("Contacts saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
