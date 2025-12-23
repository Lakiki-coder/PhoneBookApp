import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PhoneBooksTest {

    PhoneBooks phoneBooks;
    PhoneBook phoneBook;

    @BeforeEach
    public void setUp(){
        phoneBooks = new PhoneBooks();
        phoneBook = new PhoneBook("Ibliss");
    }

    @Test
    public void testIfPhoneBookIsEmpty(){
        assertTrue(phoneBooks.isEmpty());
    }
    @Test
    public void testIfICanCreatePhoneBook(){
        phoneBooks.addPhoneBook(phoneBook);
        assertFalse(phoneBooks.isEmpty());
        assertEquals(1,phoneBooks.size());
    }

    @Test
    public void testIfDeletePhoneBook(){
        phoneBooks.addPhoneBook(phoneBook);
        phoneBooks.deletePhoneBook(phoneBook);
        assertTrue(phoneBooks.isEmpty());
    }

    @Test
    public void testIfICanFindPhoneBook(){
        phoneBooks.addPhoneBook(phoneBook);
        PhoneBook search = phoneBooks.findPhoneBook("Ibliss");
        assertNotNull(search);
        assertEquals("Ibliss", search.getOwnerName());
    }

}
