import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
public class Practiice3 extends Application {
	
	public void start(Stage stage){
	
	RadioButton rd1 = new RadioButton("MALE");
	RadioButton rd2 = new RadioButton("FEMALE");
	RadioButton rd3 = new RadioButton("TRANSGENDER");
	RadioButton rd4 = new RadioButton("CHILD");
	ToggleGroup group = new ToggleGroup();
	rd1.setToggleGroup(group);
	rd2.setToggleGroup(group);
	rd3.setToggleGroup(group);
	rd4.setToggleGroup(group);
	
	Button btn = new Button("sumbit");
	btn.setOnAction(e-> {
	RadioButton selected = (RadioButton) group.getSelectedToggle();
	if (selected  != null){
	System.out.println(selected.getText());}
	});
	
	VBox vb = new VBox(5,rd1,rd2,rd3,rd4,btn);
	Scene scene = new Scene(vb,400,300);
	stage.setTitle("RadioButton");
	stage.setScene(scene);
	stage.show();

}
}	
