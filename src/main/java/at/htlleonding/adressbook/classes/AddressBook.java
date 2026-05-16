package at.htlleonding.adressbook.classes;

import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import java.util.function.Predicate;

public class AddressBook {
    private ObservableList<Contact> contacts = FXCollections.observableArrayList();
    private FilteredList<Contact> filteredContacts = new FilteredList<>(contacts);
    private static AddressBook instance;
    private DatabaseContact databaseContact;
    private SimpleIntegerProperty count = new SimpleIntegerProperty();
    public AddressBook() {
        databaseContact = new DatabaseContact();
        count.bind(Bindings.size(filteredContacts));
    }

    public void loadContactsDB() {
        contacts.addAll(databaseContact.getContacts());
    }

    public static AddressBook getInstance() {
        if(instance == null){
            instance = new AddressBook();
        }
        return instance;
    }

    public boolean addContact(Contact contact){
        boolean val =databaseContact.insertContact(contact);
        if(!val) return false;
        contacts.add(contact);
        return true;
    }

    public boolean removeContact(Contact contact){
        boolean val = databaseContact.deleteContact(contact.getId());
        if(!val) return false;
        contacts.remove(contact);
        return true;
    }

    public boolean updateContact(Contact contact){
        boolean val  =databaseContact.updateContact(contact);
        if(!val) return false;
        contacts.set(contacts.indexOf(contact), contact);
        return true;
    }

    public SimpleIntegerProperty getCount() {
        return count;
    }

    public void setFilter(Predicate<Contact> predicate) {
        filteredContacts.setPredicate(predicate);
    }



    public ObservableList<Contact> getContacts() {
        return FXCollections.unmodifiableObservableList(filteredContacts);
    }
}
