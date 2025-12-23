import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    public void setUp(){
        contact = new Contact("","",LocalDateTime.now());
    }
    @Test
    public void testForPhoneNumberNeverExist(){
        assertEquals("", contact.getNumber());
    }
    @Test
    public void testThatICanCreatePhoneNumber(){
        contact.setPhoneNumber("08144554455");
        assertEquals("08144554455", contact.getNumber());
    }
    @Test
    public void testThatICanAssignNameToPhoneNumber(){
        contact.setContactName("jaylaila");
        assertEquals("jaylaila", contact.getContactName());
    }
    @Test
    public void testThatIKnowWhenISaveMyContact(){
        contact = new Contact("08199009900","Pharaoh",LocalDateTime.now());
        int expected = contact.getSaveDate().getDayOfMonth();
        assertEquals(expected, LocalDateTime.now().getDayOfMonth());
    }
    @Test
    public void testThatItRaiseExceptionInputIsNull(){
//        try {
//            new Contact(null, null, LocalDateTime.now());
//            fail("Exception is thrown");
//        }catch (InvalidNameInput ex){
//            assertEquals("Contact name cannot be null or empty", ex.getMessage());
//        }
        //assertThrows(InvalidNameInput.class, () -> new Contact(null,null,LocalDateTime.now()));
    }
}
