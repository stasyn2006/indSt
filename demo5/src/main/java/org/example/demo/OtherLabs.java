package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OtherLabs {

    // Блок 1: картинка
    @FXML private Label text;
    @FXML private Button choose;
    @FXML private ImageView imageView;

    private Image image2;

    // Блок 2: Практична 6
    @FXML private CheckBox cb1;
    @FXML private CheckBox cb2;
    @FXML private CheckBox cb3;
    @FXML private CheckBox cb4;

    @FXML private ChoiceBox<String> choiceBox;
    @FXML private ComboBox<String> comboBox;

    @FXML private RadioButton rb1;
    @FXML private RadioButton rb2;
    @FXML private RadioButton rb3;
    @FXML private RadioButton rb4;

    @FXML private Label lblResult;

    private ToggleGroup radioGroup;

    // Блок 3: Практична 7
    @FXML private DatePicker myDatePicker;
    @FXML private Label dateLabel;

    @FXML private ColorPicker myColorPicker;
    @FXML private AnchorPane colorPane;

    @FXML private Slider mySlider;
    @FXML private Label sliderLabel;

    @FXML private MediaView mediaView;
    private MediaPlayer mediaPlayer;

    @FXML
    public void initialize() {

        // Блок 1: зображення
        imageView.setImage(new Image(getClass().getResourceAsStream("1.png")));
        image2 = new Image(getClass().getResourceAsStream("2.png"));
        text.setText("Натисніть кнопку, щоб змінити картинку");

        // Блок 2: Практична 6
        if (choiceBox != null) {
            choiceBox.getItems().addAll("Варіант A", "Варіант B", "Варіант C");
            choiceBox.setValue("Варіант A");
        }

        if (comboBox != null) {
            comboBox.getItems().addAll("Пункт 1", "Пункт 2", "Пункт 3");
            comboBox.setValue("Пункт 1");
        }

        radioGroup = new ToggleGroup();
        rb1.setToggleGroup(radioGroup);
        rb2.setToggleGroup(radioGroup);
        rb3.setToggleGroup(radioGroup);
        rb4.setToggleGroup(radioGroup);
        lblResult.setText("Результат: ");

        // Блок 3: Практична 7
        if (myDatePicker != null) {
            myDatePicker.setValue(LocalDate.now());
            dateLabel.setText("");
        }

        if (myColorPicker != null) {
            myColorPicker.setValue(Color.WHITE);
            colorPane.setStyle("-fx-border-color: black; -fx-background-color: white;");
        }

        if (mySlider != null) {
            mySlider.valueProperty().addListener((obs, oldVal, newVal) ->
                    sliderLabel.setText(newVal.intValue() + " балів"));
            sliderLabel.setText((int) mySlider.getValue() + " балів");
        }
    }

    // ===== БЛОК 1: Зміна картинки =====
    @FXML
    void changeLabel(ActionEvent event){
        imageView.setImage(image2);
        text.setText("Картинку змінено");
        choose.setDisable(true);
    }

    // ===== БЛОК 2: Перевірка відповідей (Практична 6) =====
    @FXML
    void checkAnswers(ActionEvent event) {
        StringBuilder sb = new StringBuilder("Результат:\n");

        sb.append("CheckBox: ");
        boolean anyCb = false;
        if (cb1.isSelected()) { sb.append("1 "); anyCb = true; }
        if (cb2.isSelected()) { sb.append("2 "); anyCb = true; }
        if (cb3.isSelected()) { sb.append("3 "); anyCb = true; }
        if (cb4.isSelected()) { sb.append("4 "); anyCb = true; }
        if (!anyCb) sb.append("нічого не обрано");
        sb.append("\n");

        sb.append("ChoiceBox: ");
        sb.append(choiceBox.getValue() != null ? choiceBox.getValue() : "не обрано");
        sb.append("\n");

        sb.append("ComboBox: ");
        sb.append(comboBox.getValue() != null ? comboBox.getValue() : "не обрано");
        sb.append("\n");

        sb.append("RadioButton: ");
        if (radioGroup.getSelectedToggle() != null &&
                radioGroup.getSelectedToggle() instanceof RadioButton rb) {
            sb.append(rb.getText());
        } else {
            sb.append("нічого не обрано");
        }

        lblResult.setText(sb.toString());
    }

    // ===== БЛОК 3: DatePicker =====
    @FXML
    void getDate(ActionEvent event) {
        LocalDate date = myDatePicker.getValue();
        if (date != null) {
            String formatted = date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
            dateLabel.setText(formatted);
        } else {
            dateLabel.setText("Оберіть дату");
        }
    }

    // ===== БЛОК 3: ColorPicker =====
    @FXML
    void changeColor(ActionEvent event) {
        Color c = myColorPicker.getValue();
        if (c == null) return;

        String rgb = String.format("#%02X%02X%02X",
                (int) (c.getRed() * 255),
                (int) (c.getGreen() * 255),
                (int) (c.getBlue() * 255));

        colorPane.setStyle("-fx-border-color: black; -fx-background-color: " + rgb + ";");
    }

    // ===== БЛОК 3: MediaView + FileChooser =====
    @FXML
    void openFile(ActionEvent event) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Вибір відео");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Відео файли", "*.mp4", "*.m4v", "*.flv", "*.mpeg", "*.mpg")
        );

        Stage stage = (Stage) mediaView.getScene().getWindow();
        File file = chooser.showOpenDialog(stage);

        if (file != null) {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            Media media = new Media(file.toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);
            mediaPlayer.play();
        }
    }

    @FXML
    void playMedia(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    @FXML
    void pauseMedia(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    @FXML
    void resetMedia(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.seek(Duration.ZERO);
            mediaPlayer.play();
        }
    }
}
