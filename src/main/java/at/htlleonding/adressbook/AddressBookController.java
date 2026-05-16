package at.htlleonding.adressbook;


import at.htlleonding.adressbook.classes.AddressBook;
import at.htlleonding.adressbook.classes.Contact;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.Objects;

public class AddressBookController {

    @FXML
    private TextField searchField, emailField, phoneField, nameField, idField;
    @FXML
    private ListView<Contact> contactDisplay;
    @FXML
    private Label count;

    private final AddressBook addressBook = AddressBook.getInstance();

    private Contact selectedContact = null;

    public void initialize() {
        contactDisplay.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectedContact = newValue;
            if(newValue != null) {
                displayContact(selectedContact);
            }
        });
        addressBook.loadContactsDB();
        contactDisplay.setItems(addressBook.getContacts());
        idField.setEditable(false);
        count.textProperty().bind(Bindings.format("Number of Contacts: %d", addressBook.getCount()));
    }

    @FXML
    private void onAddButtonClicked() {
        try {
            String email = emailField.getText();
            String phone = phoneField.getText();
            String name = nameField.getText();

            Contact contact = new Contact(phone, email, name);
            boolean val = addressBook.addContact(contact);
            if(!val) {
                throw new Exception();
            }
            resetInputFields();
        }catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Error, while adding contact. Please check input fields again");
            alert.showAndWait();
        }
    }

    @FXML
    private void onSaveButtonClicked() {
        try {
            String email = emailField.getText();
            String phone = phoneField.getText();
            String name = nameField.getText();

            if(Objects.equals(selectedContact.getEmail(), email) && selectedContact.getPhoneNumber().equals(phone) && selectedContact.getName().equals(name)) {
                resetInputFields();
                return;
            }
            selectedContact.setEmail(email);
            selectedContact.setPhoneNumber(phone);
            selectedContact.setName(name);
            if(!addressBook.updateContact(selectedContact)) throw new Exception();
            resetInputFields();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Error, while saving contact. Please check input fields again");
            alert.showAndWait();
        }
    }

    @FXML
    private void onDeleteButtonClicked() {
        try {
            if(!addressBook.removeContact(selectedContact)){
                throw new Exception();
            }
            resetInputFields();
        }catch (Exception e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Error, while deleting.");
            alert.showAndWait();
        }
    }

    @FXML
    private void onSearchButtonClicked() {
        String search = searchField.getText();
        if(search.isEmpty()) addressBook.setFilter(t->true);
        addressBook.setFilter(t -> t.getEmail().contains(search) || t.getName().contains(search));
    }

    private void displayContact(Contact contact) {
        emailField.setText(contact.getEmail());
        nameField.setText(contact.getName());
        phoneField.setText(contact.getPhoneNumber());
        idField.setText(String.valueOf(contact.getId()));
    }

    private void resetInputFields() {
        emailField.clear();
        phoneField.clear();
        idField.clear();
        nameField.clear();
        selectedContact = null;
        contactDisplay.getSelectionModel().clearSelection();
    }
}
