import java.util.ArrayList;

public class AddressBook {

    private ArrayList<Contact> contactList = new ArrayList<>();

    // UC1 - Add Contact
    public void addContact(Contact contact) {
        contactList.add(contact);
        System.out.println("Contact Added Successfully!");
    }

    // Display Contacts
    public void displayContacts() {

        if (contactList.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact contact : contactList) {
            System.out.println(contact);
            System.out.println("-------------------------");
        }
    }

    // UC2 - Edit Contact
    public void editContact(String firstName, String newAddress,
                            String newCity, String newState,
                            String newZip, String newPhone,
                            String newEmail) {

        for (Contact contact : contactList) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)) {

                contact.setAddress(newAddress);
                contact.setCity(newCity);
                contact.setState(newState);
                contact.setZip(newZip);
                contact.setPhoneNumber(newPhone);
                contact.setEmail(newEmail);

                System.out.println("Contact Updated Successfully!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    // UC3 - Delete Contact
    public void deleteContact(String firstName) {

        Contact contactToDelete = null;

        for (Contact contact : contactList) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                contactToDelete = contact;
                break;
            }
        }

        if (contactToDelete != null) {
            contactList.remove(contactToDelete);
            System.out.println("Contact Deleted Successfully!");
        } else {
            System.out.println("Contact not found.");
        }
    }
}