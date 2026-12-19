import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

/** Checks construction, field limits, and preservation of values after rejected edits. */
public class ContactTest {
    private Contact validContact() {
        return new Contact("C100", "Maya", "Brooks", "0123456789", "42 Pine Street");
    }

    @Test
    void storesValidValues() {
        Contact contact = validContact();
        assertAll(
            () -> assertEquals("C100", contact.getContactId()),
            () -> assertEquals("Maya", contact.getFirstName()),
            () -> assertEquals("Brooks", contact.getLastName()),
            () -> assertEquals("0123456789", contact.getPhone()),
            () -> assertEquals("42 Pine Street", contact.getAddress())
        );
    }

    @Test
    void acceptsMaximumFieldLengths() {
        Contact contact = new Contact("1234567890", "ABCDEFGHIJ", "KLMNOPQRST",
                "0000000000", "123456789012345678901234567890");
        assertAll(
            () -> assertEquals(10, contact.getContactId().length()),
            () -> assertEquals(10, contact.getFirstName().length()),
            () -> assertEquals(10, contact.getLastName().length()),
            () -> assertEquals(30, contact.getAddress().length())
        );
    }

    @Test
    void rejectsNullAndOverlongIds() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact(null, "Maya", "Brooks", "0123456789", "42 Pine Street"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("12345678901", "Maya", "Brooks", "0123456789", "42 Pine Street"));
    }

    @Test
    void rejectsNullAndOverlongFirstNames() {
        for (String value : new String[] {null, "ABCDEFGHIJK"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C100", value, "Brooks", "0123456789", "42 Pine Street"));
        }
    }

    @Test
    void rejectsNullAndOverlongLastNames() {
        for (String value : new String[] {null, "ABCDEFGHIJK"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C100", "Maya", value, "0123456789", "42 Pine Street"));
        }
    }

    @Test
    void rejectsInvalidPhones() {
        for (String value : new String[] {null, "", "123456789", "12345678901",
                "12345a7890", "123 567890", "123-567890", "+123456789"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C100", "Maya", "Brooks", value, "42 Pine Street"));
        }
    }

    @Test
    void rejectsNullAndOverlongAddresses() {
        for (String value : new String[] {null, "1234567890123456789012345678901"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C100", "Maya", "Brooks", "0123456789", value));
        }
    }

    @Test
    void updatesDetailsAtMaximumLengthsWithoutChangingId() {
        Contact contact = validContact();
        contact.setFirstName("ABCDEFGHIJ");
        contact.setLastName("KLMNOPQRST");
        contact.setPhone("9999999999");
        contact.setAddress("123456789012345678901234567890");
        assertAll(
            () -> assertEquals("C100", contact.getContactId()),
            () -> assertEquals("ABCDEFGHIJ", contact.getFirstName()),
            () -> assertEquals("KLMNOPQRST", contact.getLastName()),
            () -> assertEquals("9999999999", contact.getPhone()),
            () -> assertEquals("123456789012345678901234567890", contact.getAddress())
        );
    }

    @Test
    void rejectedUpdatesPreserveOriginalValues() {
        Contact contact = validContact();
        for (String value : new String[] {null, "ABCDEFGHIJK"}) {
            assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(value));
            assertThrows(IllegalArgumentException.class, () -> contact.setLastName(value));
        }
        for (String value : new String[] {null, "", "123456789", "12345678901",
                "12345a7890", "123 567890", "123-567890"}) {
            assertThrows(IllegalArgumentException.class, () -> contact.setPhone(value));
        }
        for (String value : new String[] {null, "1234567890123456789012345678901"}) {
            assertThrows(IllegalArgumentException.class, () -> contact.setAddress(value));
        }
        assertAll(
            () -> assertEquals("Maya", contact.getFirstName()),
            () -> assertEquals("Brooks", contact.getLastName()),
            () -> assertEquals("0123456789", contact.getPhone()),
            () -> assertEquals("42 Pine Street", contact.getAddress())
        );
    }

    @Test
    void contactIdIsPrivateAndFinal() throws NoSuchFieldException {
        int modifiers = Contact.class.getDeclaredField("contactId").getModifiers();
        assertTrue(Modifier.isPrivate(modifiers));
        assertTrue(Modifier.isFinal(modifiers));
    }
}
