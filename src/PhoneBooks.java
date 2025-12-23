import java.util.ArrayList;

public class PhoneBooks {

   private ArrayList<PhoneBook> phoneBook = new ArrayList<>();

        public void addPhoneBook(PhoneBook phoneBookEntry) {
            phoneBook.add(phoneBookEntry);
        }

        public void deletePhoneBook(PhoneBook phoneBookEntry) {
            phoneBook.remove(phoneBookEntry);
        }

    public PhoneBook findPhoneBook(String name) {
        for (PhoneBook phone : phoneBook) {
            if (phone.getOwnerName().equalsIgnoreCase(name)) {
                return phone;
            }
        }
        throw new InvalidPhoneBookException("PhoneBook not found");
    }


    public boolean isEmpty() {
            return phoneBook.isEmpty();
        }

        public int size() {
            return phoneBook.size();
        }


}
