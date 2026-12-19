import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Checks ID uniqueness and verifies that edits and deletions spare other contacts. */
public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("C100", "Maya", "Brooks", "0123456789", "42 Pine Street"));
        service.addContact(new Contact("C200", "Noah", "Reed", "9876543210", "15 Oak Avenue"));
    }

    @Test
    void addsContactsWithDifferentIds() {
        assertEquals("Maya", service.getContact("C100").getFirstName());
        assertEquals("Noah", service.getContact("C200").getFirstName());
    }

    @Test
    void rejectsDuplicateIdWithoutReplacingOriginal() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(new Contact("C100", "Other", "Person", "1111111111", "Elsewhere")));
        assertEquals("Maya", service.getContact("C100").getFirstName());
        assertEquals("42 Pine Street", service.getContact("C100").getAddress());
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesOnlyRequestedContact() {
        service.deleteContact("C100");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("C100"));
        assertEquals("Noah", service.getContact("C200").getFirstName());
    }

    @Test
    void allowsReusingDeletedId() {
        service.deleteContact("C100");
        service.addContact(new Contact("C100", "Lena", "Hill", "1112223333", "8 Elm Road"));
        assertEquals("Lena", service.getContact("C100").getFirstName());
    }

    @Test
    void updatesFirstNameById() {
        service.updateFirstName("C100", "ABCDEFGHIJ");
        assertEquals("ABCDEFGHIJ", service.getContact("C100").getFirstName());
        assertEquals("Brooks", service.getContact("C100").getLastName());
        assertEquals("0123456789", service.getContact("C100").getPhone());
        assertEquals("42 Pine Street", service.getContact("C100").getAddress());
        assertOtherContactUnchanged();
    }

    @Test
    void updatesLastNameById() {
        service.updateLastName("C100", "ABCDEFGHIJ");
        assertEquals("ABCDEFGHIJ", service.getContact("C100").getLastName());
        assertEquals("Maya", service.getContact("C100").getFirstName());
        assertOtherContactUnchanged();
    }

    @Test
    void updatesPhoneById() {
        service.updatePhone("C100", "0000000000");
        assertEquals("0000000000", service.getContact("C100").getPhone());
        assertOtherContactUnchanged();
    }

    @Test
    void updatesAddressById() {
        service.updateAddress("C100", "123456789012345678901234567890");
        assertEquals("123456789012345678901234567890", service.getContact("C100").getAddress());
        assertOtherContactUnchanged();
    }

    @Test
    void rejectsInvalidUpdatesWithoutChangingStoredContact() {
        for (String value : new String[] {null, "ABCDEFGHIJK"}) {
            assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C100", value));
            assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C100", value));
        }
        for (String value : new String[] {null, "", "123456789", "12345678901",
                "12345a7890", "123 567890", "123-567890"}) {
            assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C100", value));
        }
        for (String value : new String[] {null, "1234567890123456789012345678901"}) {
            assertThrows(IllegalArgumentException.class, () -> service.updateAddress("C100", value));
        }
        Contact contact = service.getContact("C100");
        assertEquals("Maya", contact.getFirstName());
        assertEquals("Brooks", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("42 Pine Street", contact.getAddress());
        assertOtherContactUnchanged();
    }

    @Test
    void rejectsUnknownAndNullIds() {
        for (String id : new String[] {"missing", null}) {
            assertThrows(IllegalArgumentException.class, () -> service.getContact(id));
            assertThrows(IllegalArgumentException.class, () -> service.deleteContact(id));
            assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(id, "Lena"));
            assertThrows(IllegalArgumentException.class, () -> service.updateLastName(id, "Hill"));
            assertThrows(IllegalArgumentException.class, () -> service.updatePhone(id, "1112223333"));
            assertThrows(IllegalArgumentException.class, () -> service.updateAddress(id, "8 Elm Road"));
        }
        assertEquals("Maya", service.getContact("C100").getFirstName());
        assertOtherContactUnchanged();
    }

    @Test
    void separateServicesHaveIndependentStorage() {
        ContactService otherService = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> otherService.getContact("C100"));
        otherService.addContact(new Contact("C100", "Lena", "Hill", "1112223333", "8 Elm Road"));
        assertEquals("Maya", service.getContact("C100").getFirstName());
        assertEquals("Lena", otherService.getContact("C100").getFirstName());
    }

    private void assertOtherContactUnchanged() {
        assertEquals("C100", service.getContact("C100").getContactId());
        Contact other = service.getContact("C200");
        assertEquals("C200", other.getContactId());
        assertEquals("Noah", other.getFirstName());
        assertEquals("Reed", other.getLastName());
        assertEquals("9876543210", other.getPhone());
        assertEquals("15 Oak Avenue", other.getAddress());
    }
}
