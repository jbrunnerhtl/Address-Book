package at.htlleonding.adressbook.classes;

import java.util.Objects;

public class Contact {
    private int id;
    private static int lastId = 0;
    private String phoneNumber;
    private String email;
    private String name;

    private static final String emailRegex = "^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$";

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Contact(String phoneNumber, String email, String name ) {
        lastId++;
        this.id = lastId;
        setPhoneNumber(phoneNumber);
        setEmail(email);
        this.name = name;
    }

    public static Contact parseFromDB(int id, String phoneNumber, String email, String name) {
        Contact contact = new Contact(phoneNumber, email, name);
        contact.setId(id);
        lastId=id;
        return contact;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        if(!email.matches(emailRegex)){
            throw new IllegalArgumentException("Invalid email");
        }
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setPhoneNumber(String phoneNumber) {
        for (int i = 0; i < phoneNumber.length(); i++) {
            if(phoneNumber.charAt(i) != '-' && (i != 0 && phoneNumber.charAt(i) == '+') && !Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("Invalid phone number");
            }
        }
        this.phoneNumber = phoneNumber;
    }
    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return id == contact.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
