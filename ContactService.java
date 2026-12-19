import java.util.HashMap;
import java.util.Map;

/** Stores contacts in memory and locates each contact by its unique ID. */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    /** Stores a new contact. A null contact or duplicate ID leaves storage unchanged. */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Missing IDs are rejected consistently for retrieval, deletion, and updates.
    /** Returns the stored contact or throws IllegalArgumentException if the ID is absent. */
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID was not found.");
        }
        return contact;
    }

    /** Removes only the matching contact and rejects an unknown ID. */
    public void deleteContact(String contactId) {
        getContact(contactId);
        contacts.remove(contactId);
    }

    /** Updates the first name of the matching contact using its field validation. */
    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    /** Updates the last name of the matching contact using its field validation. */
    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    /** Updates the phone number of the matching contact using its field validation. */
    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    /** Updates the address of the matching contact using its field validation. */
    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }
}
