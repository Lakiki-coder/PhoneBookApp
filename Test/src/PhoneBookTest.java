import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


public class PhoneBookTest {
    private PhoneBook phoneBook;
    private Contact contact;


    @BeforeEach
    public void setUp() {
        contact = new Contact("08101010101","Lagbaja", LocalDateTime.now());
        phoneBook = new PhoneBook("jaymaima" );
    }

    @Test
    public void testIfContactIsEmpty() {
        assertTrue(phoneBook.isEmpty());
    }

    @Test
    public void testThatICanDisplayAllContacts() {
        for (int i = 0;i < 5;i++){
            contact = new Contact("08101010101","Lagbaja", LocalDateTime.now());
            phoneBook.addContact(contact);
        }
        assertEquals(5, phoneBook.getContacts().size());
    }

    @Test
    public void testIfICanAddContact() {
        phoneBook.addContact(contact);
        assertTrue(phoneBook.getContacts().contains(contact));
    }
    @Test
    public void testIfICanDeleteContact(){
        phoneBook.addContact(contact);
        phoneBook.deleteContact(String.valueOf(contact));
        assertFalse(phoneBook.getContacts().contains(contact));
        }

    @Test
    public void testIfICanFindContact(){
        phoneBook.addContact(contact);
        Contact searchContact = phoneBook.findContact("08101010101");
        assertNotNull(searchContact);
        assertEquals("Lagbaja", searchContact.getContactName());
    }
    @Test
    public void testIfICanEditAnExistingContact(){
        phoneBook.addContact(contact);

    }
}