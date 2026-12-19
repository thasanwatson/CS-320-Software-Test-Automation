/**
 * A contact whose ID stays fixed while validated contact details can change.
 * ID uniqueness is enforced by ContactService.
 */
public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /** Creates a contact after validating the permanent ID and all four editable fields. */
    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        validateLength(contactId, 10, "Contact ID");
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    private static void validateLength(String value, int maximum, String field) {
        if (value == null || value.length() > maximum) {
            throw new IllegalArgumentException(field + " cannot be null or exceed "
                    + maximum + " characters.");
        }
    }

    /** Returns the permanent key used by the service. */
    public String getContactId() { return contactId; }
    /** Returns the current first name. */
    public String getFirstName() { return firstName; }
    /** Returns the current last name. */
    public String getLastName() { return lastName; }
    /** Returns the current phone number. */
    public String getPhone() { return phone; }
    /** Returns the current address. */
    public String getAddress() { return address; }

    /** Replaces the first name only after checking for a non-null value of at most 10 characters. */
    public void setFirstName(String firstName) {
        validateLength(firstName, 10, "First name");
        this.firstName = firstName;
    }

    /** Replaces the last name only after checking for a non-null value of at most 10 characters. */
    public void setLastName(String lastName) {
        validateLength(lastName, 10, "Last name");
        this.lastName = lastName;
    }

    /** Replaces the phone number only after checking for exactly ten digits. */
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits.");
        }
        this.phone = phone;
    }

    /** Replaces the address only after checking for a non-null value of at most 30 characters. */
    public void setAddress(String address) {
        validateLength(address, 30, "Address");
        this.address = address;
    }
}
