import java.util.ArrayList;

public class PhoneBook {

    private ArrayList<Contact> contacts = new ArrayList<>();
    private String name;

    public PhoneBook(String name) {
        this.name = name;
    }

    public boolean isEmpty() {
        return contacts.isEmpty();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
    }
    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void deleteContact(String contact) {
        for (Contact cons : contacts) {
            if (cons.getContactName().equals(contact)) {
                contacts.remove(cons);
            }
        }
    }

    public Contact findContact(String contact) {
        for (Contact cont : contacts) {
            if (cont.getNumber().equals(contact)) {
                return cont;
            }
        }
            throw new InvalidContactInputException("Contact not found");
    }
    @Override
    public String toString(){
        return "Name: " + this.name + ", Phone: " + this.contacts;
    }

    public String getOwnerName() {
        return this.name;
    }
}
