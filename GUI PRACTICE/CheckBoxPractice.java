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
import javafx.scene.control.CheckBox;
public class CheckBoxPractice extends Application {

	public void start(Stage stage){
	
	CheckBox c1 = new CheckBox("reading");
	CheckBox c2 = new CheckBox("traveling");
	CheckBox c3 = new CheckBox("sports");
		c1.setOnAction(e -> {
            if (c1.isSelected()) {
                System.out.println("Reading Selected");
            }
            else {
                System.out.println("Reading Unselected");
            }
        });

        c2.setOnAction(e -> {
            if (c2.isSelected()) {
                System.out.println("traveling Selected");
            }
            else {
                System.out.println("traveling Unselected");
            }
        });

        c3.setOnAction(e -> {
            if (c3.isSelected()) {
                System.out.println("Sports Selected");
            }
            else {
                System.out.println("Sports Unselected");
            }
        });
		
	VBox vb = new VBox(5,c1,c2,c3);
	Scene scene = new Scene(vb,400,300);
	stage.setTitle("CHECKBOX");
	stage.setScene(scene);
	stage.show();

}
}	
