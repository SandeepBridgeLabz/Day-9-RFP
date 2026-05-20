import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book");

        Scanner scanner = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        while (true) {

            System.out.println("\nChoose an Option:");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // UC1
                case 1:

                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();

                    System.out.print("Enter State: ");
                    String state = scanner.nextLine();

                    System.out.print("Enter ZIP: ");
                    String zip = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    Contact contact = new Contact(
                            firstName,
                            lastName,
                            address,
                            city,
                            state,
                            zip,
                            phone,
                            email
                    );

                    addressBook.addContact(contact);
                    break;

                // UC2
                case 2:

                    System.out.print("Enter First Name to Edit: ");
                    String editName = scanner.nextLine();

                    System.out.print("Enter New Address: ");
                    String newAddress = scanner.nextLine();

                    System.out.print("Enter New City: ");
                    String newCity = scanner.nextLine();

                    System.out.print("Enter New State: ");
                    String newState = scanner.nextLine();

                    System.out.print("Enter New ZIP: ");
                    String newZip = scanner.nextLine();

                    System.out.print("Enter New Phone Number: ");
                    String newPhone = scanner.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();

                    addressBook.editContact(
                            editName,
                            newAddress,
                            newCity,
                            newState,
                            newZip,
                            newPhone,
                            newEmail
                    );

                    break;

                // UC3
                case 3:

                    System.out.print("Enter First Name to Delete: ");
                    String deleteName = scanner.nextLine();

                    addressBook.deleteContact(deleteName);

                    break;

                // Display
                case 4:
                    addressBook.displayContacts();
                    break;

                // Exit
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}