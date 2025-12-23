import java.time.LocalDateTime;

public class Contact {
    private String phoneNumber;
    private String contactName;
    private LocalDateTime saveDate;
    public Contact(String phoneNumber, String contactName, LocalDateTime saveDate) {

        this.phoneNumber = phoneNumber;
        this.contactName = contactName;
        this.saveDate = saveDate;
    }

    public void setPhoneNumber(String phoneNumber)  {
        if(contactName == null || contactName.isEmpty())
            throw new InvalidNameInputException("Contact name cannot be null or empty");
        this.phoneNumber = phoneNumber;
    }
    public void setContactName(String contactName) {
        if(phoneNumber == null || phoneNumber.isEmpty()){
            throw new InvalidNumberInputException("Phone number cannot be null or empty");
        }
        this.contactName = contactName;
    }
    public String getNumber() {
        return phoneNumber;
    }

    public String getContactName() {
        return contactName;
    }

    public LocalDateTime getSaveDate() {
        return saveDate;
    }

    public String toString(){
        return contactName +" - " + phoneNumber ;
    }
}

