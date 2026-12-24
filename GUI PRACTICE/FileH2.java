import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;


public class FileH extends Application {

		public void start(Stage stage ){
// CHECKBOX

	 @Override
    public void start(Stage stage) {
        CheckBox java = new CheckBox("Java");
        CheckBox python = new CheckBox("Python");
        CheckBox cpp = new CheckBox("C++");
        Button clear = new Button("Clear");

        clear.setOnAction(e -> {
            java.setSelected(false);
            python.setSelected(false);
            cpp.setSelected(false);
        });

// COMBOBOX

  @Override
    public void start(Stage stage) {
        ComboBox<String> combo = new ComboBox<>();
        combo.getItems().addAll("Lahore", "Karachi", "Islamabad");
        combo.setPromptText("City select karein");

        // Clear ke baad prompt text dobara dikhane ke liye
        combo.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? combo.getPromptText() : item);
            }
        });

//SLIDER
  @Override
    public void start(Stage stage) {
        Slider slider = new Slider(0, 100, 0);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(25);

        Label label = new Label("Value: 0");
        slider.valueProperty().addListener((obs, oldValue, newValue) ->
                label.setText("Value: " + newValue.intValue()));

        Button clear = new Button("Clear");
        clear.setOnAction(e -> slider.setValue(0));

//CHOICEBOX
 @Override
    public void start(Stage stage) {
        ChoiceBox<String> choice = new ChoiceBox<>();
        choice.getItems().addAll("Red", "Green", "Blue");

        Button clear = new Button("Clear");
        clear.setOnAction(e -> choice.setValue(null));
//RADIO BUTTON
  @Override
    public void start(Stage stage) {
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");

        // ToggleGroup se aik waqt mein sirf aik select hota hai
        ToggleGroup group = new ToggleGroup();
        male.setToggleGroup(group);
        female.setToggleGroup(group);

        Button clear = new Button("Clear");
        clear.setOnAction(e -> group.selectToggle(null));

// LISTVIEW
@Override
    public void start(Stage stage) {
        ListView<String> list = new ListView<>();
        list.getItems().addAll("Apple", "Mango", "Banana", "Orange");
        list.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        list.setPrefHeight(150);

        Button clear = new Button("Clear");
        clear.setOnAction(e -> list.getSelectionModel().clearSelection());
