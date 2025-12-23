import javax.swing.*;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.io.*;
import java.io.File;

public class MainApplication {

    private static PhoneBooks phoneBooks = new PhoneBooks();
    static File file;
  static {
      try {
          file = new File("C:\\Users\\USER\\Desktop\\PhoneBooks.txt");
          PrintWriter sendOut = new PrintWriter(file);
          if(!file.exists()){
           file.createNewFile();
          }
      }catch(IOException e){
          throw new FileInExistenceException("File already exists");
      }
  }
        private static final Scanner input;

        static {
            try {
                input = new Scanner(file);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    //private static final Scanner input = new Scanner(System.in);
//    if(file.exists()){
//        print("Phone books file already exists");
//        System.exit(1);
//    }
//    file.createNewFile();

        public static void main (String[]args){
            while (true) {
                String menu = """
                        =============================
                         PHONEBOOK APPLICATION
                         =============================
                         1 -> Create a new PhoneBook
                         2 -> Delete a PhoneBook
                         3 -> Add Contact to a PhoneBook
                         4 -> Show Contacts in a PhoneBook
                         5 -> Delete Contact from a PhoneBook
                         6 -> Exit
                        \s
                         Select an option:
                       \s""";


                int userChoice = inputInt(menu);
                //input.nextLine();

                switch (userChoice) {
                    case 1 -> createPhoneBook();
                    case 2 -> deletePhoneBook();
                    case 3 -> addContactToPhoneBook();
                    case 4 -> showContactsInPhoneBook();
                    case 5 -> deleteContactFromPhoneBook();
                    case 6 -> {
                        print("Exiting PhoneBook App...");
                        System.exit(0);
                    }
                    default -> print("Invalid option! Try again.");
                }
            }
        }

        private static void createPhoneBook () {
            String user = input("Enter phonebook owner's name: ");
            PhoneBook phoneBook = new PhoneBook(user);
            phoneBooks.addPhoneBook(phoneBook);
            print("PhoneBook created successfully for " + user + "!\n");
        }

        private static void deletePhoneBook () {
            String name = input("Enter owner name of the phonebook to delete: ");
            try {
                PhoneBook found = phoneBooks.findPhoneBook(name);
                phoneBooks.deletePhoneBook(found);
                print("PhoneBook deleted successfully.\n");
            } catch (InvalidPhoneBookException e) {
                print(e.getMessage() + "\n");
            }
        }



        private static void addContactToPhoneBook () {
            String name = input("Enter owner name of the phonebook: ");
            try {
                PhoneBook found = phoneBooks.findPhoneBook(name);
                String contactName = input("Enter contact name: ");
                String phone = input("Enter contact phone number: ");
                Contact contact = new Contact(phone, contactName, LocalDateTime.now());
                found.addContact(contact);
                print("Contact added successfully to " + name + " PhoneBook!\n");
            } catch (InvalidPhoneBookException e) {
                print(e.getMessage() + "\n");
            }
        }

        private static void showContactsInPhoneBook () {
            String name = input("Enter owner name of the phonebook: ");
            try {
                PhoneBook found = phoneBooks.findPhoneBook(name);
                if (found.getContacts().isEmpty()) {
                    print("No contacts found in this phonebook.\n");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Contact c : found.getContacts()) {
                        sb.append(c).append("\n");
                    }

                    print("Contacts in " + name + "'s PhoneBook:\n" + sb.toString());

                    //print("Contacts in " + name + "'s PhoneBook:\n" + found.getContacts() + "\n");
                }
            } catch (InvalidPhoneBookException e) {
                print(e.getMessage() + "\n");
            }
        }

        private static void deleteContactFromPhoneBook () {
            String name = input("Enter owner name of the phonebook: ");
            try {
                PhoneBook found = phoneBooks.findPhoneBook(name);
                String contactName = input("Enter contact name to delete: ");
                found.deleteContact(contactName);
                print("Contact deleted successfully.\n");
            } catch (InvalidPhoneBookException e) {
                print(e.getMessage() + "\n");
            }
        }

        public static void print (String message){
            JOptionPane.showMessageDialog(null, message);
        }

        public static String input(String message){
            String input = JOptionPane.showInputDialog(message);
            if(input == null){
                JOptionPane.showMessageDialog(null,"You can't input null ");
                System.exit(0);
            }
            return input.trim();
        }



        public static int inputInt(String message){
            while(true){
                String input = JOptionPane.showInputDialog(message);
                if(input == null){
                    JOptionPane.showInputDialog(null,"");
                    System.exit(0);
                }
                try{
                    return Integer.parseInt(input.trim());
                }catch(NumberFormatException e){
                    JOptionPane.showMessageDialog(null,"Please enter a number.");
                }
            }
        }

}
