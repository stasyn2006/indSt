package org.example.demo;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditController {

    @FXML private TextField txtPip;
    @FXML private TextField txtPhone;
    @FXML private Button btnSave;

    private CollectionAddressBook addressBook;
    private ObservableList<Person> tableList;
    private Person editingPerson = null;


    public void setAddressBook(CollectionAddressBook addressBook) {
        this.addressBook = addressBook;
    }

    public void setTable(ObservableList<Person> tableList) {
        this.tableList = tableList;
    }

    public void setEditingPerson(Person person) {
        this.editingPerson = person;
        txtPip.setText(person.getPip());
        txtPhone.setText(person.getPhone());
    }


    @FXML
    void save() {
        String pip = txtPip.getText();
        String phone = txtPhone.getText();

        if (pip.isEmpty() || phone.isEmpty()) return;

        if (editingPerson == null) {

            Person p = new Person(pip, phone);
            addressBook.add(p);
            tableList.add(p);

        } else {

            editingPerson.setPip(pip);
            editingPerson.setPhone(phone);
            tableList.set(tableList.indexOf(editingPerson), editingPerson);
        }

        closeWindow();
    }

    @FXML
    void closeWindow() {
        Stage stage = (Stage) btnSave.getScene().getWindow();
        stage.close();
    }

}
