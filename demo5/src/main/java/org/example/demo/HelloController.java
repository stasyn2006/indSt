package org.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML private TableView<Person> table;
    @FXML private TableColumn<Person, String> colPip;
    @FXML private TableColumn<Person, String> colPhone;

    @FXML private TextField txtSearch;
    @FXML private Button btnAdd;
    @FXML private Button btnEdit;
    @FXML private Button btnDelete;
    @FXML private Button btnSearch;
    @FXML private Button btnOth;

    private final CollectionAddressBook addressBook = new CollectionAddressBook();
    private ObservableList<Person> observableList;

    @FXML
    public void initialize() {
        colPip.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getPip()));
        colPhone.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getPhone()));

        addressBook.fillTestData();

        observableList = FXCollections.observableArrayList(addressBook.getPersonList());
        table.setItems(observableList);
    }

    @FXML
    void openNewWindow(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/demo/edit.fxml")
            );
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load(), 600, 200));

            EditController controller = loader.getController();
            controller.setAddressBook(addressBook);
            controller.setTable(observableList);

            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());
            stage.setTitle("Додати / Редагувати");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void edit(ActionEvent event) {
        Person selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            alert("Помилка", "Спочатку виберіть запис для редагування!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/demo/edit.fxml")
            );
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load(), 600, 200));

            EditController controller = loader.getController();
            controller.setAddressBook(addressBook);
            controller.setTable(observableList);
            controller.setEditingPerson(selected);

            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnEdit.getScene().getWindow());
            stage.setTitle("Редагувати");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void delete(ActionEvent event) {
        Person selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            alert("Помилка", "Виберіть кого видалити!");
            return;
        }

        addressBook.delete(selected);
        observableList.remove(selected);
    }

    @FXML
    void search(ActionEvent event) {
        String text = txtSearch.getText().trim().toLowerCase();
        if (text.isEmpty()) {
            table.setItems(observableList);
            return;
        }

        ObservableList<Person> filtered = FXCollections.observableArrayList();

        for (Person p : addressBook.getPersonList()) {
            if (p.getPip().toLowerCase().contains(text) || p.getPhone().contains(text)) {
                filtered.add(p);
            }
        }

        table.setItems(filtered);
    }

    private void alert(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }

    @FXML
    void openNewWindowOtherLabs(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/demo/other.fxml")
            );
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load(), 900, 700));
            stage.setTitle("Other Labs");
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnOth.getScene().getWindow());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
