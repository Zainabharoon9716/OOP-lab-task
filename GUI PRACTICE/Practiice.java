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

public class Practiice extends Application {

	public void start(Stage stage){

		Label label1 = new Label("Name :");
		TextField text1 = new TextField();
		Label label2 = new Label("Registration number :");
		TextField text2 = new TextField();
		Button btn1 = new Button("nothing");
		btn1.setOnAction(e -> {
		System.out.println("Nothing will happen");
		});


		Button btn2 = new Button("Sumbit");
		btn2.setOnAction(e -> {
		System.out.println("Button Clicked");
		});
		HBox row1 = new HBox(40,label1,text1);
		HBox row2 = new HBox(10,label2,text2);
		HBox row3 = new HBox(10,btn1,btn2);

		VBox root =new VBox(10,row1,row2,row3);
		Scene scn = new Scene(root,300,200);
		
		
		stage.setTitle("Java Program");
		stage.setScene(scn);
		stage.show();
	}

	public static void main(String[] args){

		launch(args);
	}
}
