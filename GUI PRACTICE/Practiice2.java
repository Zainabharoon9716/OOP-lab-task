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

public class Practiice2 extends Application {
	
	public void start(Stage stage){
	
	Label label = new Label("NAME1 =");
	TextField txt1 =new TextField();
	txt1.setPromptText("enter name");
	RadioButton rd1 = new RadioButton("MALE");
	RadioButton rd2 = new RadioButton("FEMALE");

	Label label1 = new Label("NAME2 =");
	TextField txt2 =new TextField();
	txt2.setPromptText("enter name");
	RadioButton rd3 = new RadioButton("MALE");
	RadioButton rd4 = new RadioButton("FEMALE");

	Label label2 = new Label("NAME3 =");
	TextField txt3 =new TextField();
	txt3.setPromptText("enter name");
	RadioButton rd5 = new RadioButton("MALE");
	RadioButton rd6 = new RadioButton("FEMALE");

	ToggleGroup group = new ToggleGroup();
	rd1.setToggleGroup(group);
	rd2.setToggleGroup(group);
	rd3.setToggleGroup(group);
	rd4.setToggleGroup(group);
	rd5.setToggleGroup(group);
	rd6.setToggleGroup(group);

	Button btn1 = new Button("next");
	Button btn = new Button("close");
	btn.setOnAction(e-> {
	stage.close(); });



	btn1.setOnAction(e-> {
	Stage stageW = new Stage();
	stage.hide();
	Label labelW = new Label("Registration =");
	TextField txtW = new TextField();
	txtW.setPromptText("enter registration number");

	Label labelW1 = new Label("Registration1 =");
	TextField txtW1 = new TextField();
	txtW1.setPromptText("enter registration number");


	Label labelW2 = new Label("Registration2 =");
	TextField txtW2 = new TextField();
	txtW2.setPromptText("enter registration number");


	Button btn2 = new Button("save");
	Button btn3 = new Button("previous");
	Button btn4 = new Button("close");
	btn4.setOnAction(ev-> {
	stageW.close(); });

	btn3.setOnAction(event1-> {
	stageW.hide();
	stage.show();
	});
	
	btn2.setOnAction(event2-> {
	System.out.println("SAVED");
	});
	HBox hbW = new HBox(20,labelW,txtW);
	HBox hbW1 = new HBox(20,labelW1,txtW1);
	HBox hbW2 = new HBox(20,labelW2,txtW2);
	VBox vbW = new VBox(hbW,hbW1,hbW2,btn2,btn3,btn4);
	Scene sceneW = new Scene(vbW,400,300);

	stageW.setTitle("WELCOME TO THE NEXT PAGE");
	stageW.setScene(sceneW);
	stageW.show();

	
	
	});
	
	
	HBox hb = new HBox(20,label,txt1);
	VBox vb = new VBox(hb,rd1,rd2);
	HBox hb1 = new HBox(20,label1,txt2);
	VBox vb1 = new VBox(hb1,rd3,rd4);
	HBox hb2 = new HBox(20,label2,txt3);
	VBox vb2 = new VBox(hb2,rd5,rd6);
	VBox vb3 = new VBox(vb,vb1,vb2,btn1,btn);
	Scene scene = new Scene(vb3,400,300);

	stage.setTitle("java practiice2");
	stage.setScene(scene);
	stage.show();
}

public static void main(String[] args){

	launch(args);

}
}
