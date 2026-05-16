package at.htlleonding.adressbook.classes;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseContact {
    private static final String URL = "jdbc:h2:./default";
    public DatabaseContact() {
        createDefaultTables();
    }
    public boolean insertContact(Contact contact){
        try (Connection conn = DriverManager.getConnection(URL);
            var insert = conn.prepareStatement("INSERT INTO CONTACTS (ID, NAME, PHONENUMBER, EMAIL) VALUES (?, ?, ?, ?)")

        ){
            insert.setInt(1, contact.getId());
            insert.setString(2, contact.getName());
            insert.setString(3, contact.getPhoneNumber());
            insert.setString(4, contact.getEmail());
            int affectedRows = insert.executeUpdate();
            if(affectedRows == 0){
                throw new RuntimeException("Failed to insert contact record");
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public List<Contact> getContacts(){
        try (Connection conn = DriverManager.getConnection(URL);
             var stmt =conn.createStatement();
             var resultSet = stmt.executeQuery("SELECT * FROM CONTACTS");
        ) {
            List<Contact> contacts = new ArrayList<>();
            while (resultSet.next()) {
                contacts.add(Contact.parseFromDB(resultSet.getInt("ID"), resultSet.getString("PHONENUMBER"), resultSet.getString("EMAIL"), resultSet.getString("NAME")));
            }
            return contacts;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean updateContact(Contact contact){
        try (Connection conn = DriverManager.getConnection(URL);
            var stmt = conn.prepareStatement("UPDATE CONTACTS SET NAME = ?, EMAIL = ?, PHONENUMBER = ? WHERE ID = ? ")
        ){
            stmt.setString(1, contact.getName());
            stmt.setString(2, contact.getEmail());
            stmt.setString(3, contact.getPhoneNumber());
            stmt.setInt(4, contact.getId());
            int affectedRows = stmt.executeUpdate();
            if(affectedRows == 0){
                throw new RuntimeException("Failed to update contact record");
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteContact(int id){
        try (Connection conn = DriverManager.getConnection(URL);
            var stmt = conn.prepareStatement("DELETE FROM CONTACTS WHERE ID = ?");
            )
        {
            stmt.setInt(1, id);
            int affectedRows = stmt.executeUpdate();
            if(affectedRows != 1){
                throw new RuntimeException("Failed to delete contact record");
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }



    private void createDefaultTables() {
        try (Connection conn = DriverManager.getConnection(URL);
            Statement stmt = conn.createStatement();
        ){
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS CONTACTS (" +
                    "    ID INTEGER PRIMARY KEY," +
                    "    NAME VARCHAR2(100) NOT NULL," +
                    "    PHONENUMBER VARCHAR2(100) NOT NULL," +
                    "    EMAIL VARCHAR2(100) NOT NULL" +
                    ");");

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
