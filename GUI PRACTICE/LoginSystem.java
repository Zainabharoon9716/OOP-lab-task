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
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.PasswordField;

public class LoginSystem extends Application {

	public void start(Stage stage){
	
	Label label1 = new Label("USERNAME");
	RadioButton r1 = new RadioButton("MALE");
	RadioButton r2 = new RadioButton("FEMALE");
	ToggleGroup group = new ToggleGroup();
	r1.setToggleGroup(group);
	r2.setToggleGroup(group);

	TextField txt1 = new TextField();
	txt1.setPromptText("ENTER YOUR NAME");
	Label label2 = new Label("PASSWORD");
	PasswordField pf1 = new PasswordField();
	pf1.setPromptText("ENTER YOUR PASSWORD");
	Label result = new Label();
	Label result2 = new Label();
	CheckBox c1 = new CheckBox("I am not a robot");
	Button btn = new Button("Login");
	Button btn1 = new Button("Clear");
	btn1.setOnAction( e->{
	txt1.clear();
	pf1.clear();
	result.setText(" ");
	result2.setText(" ");
	c1.setSelected(false);
	r1.setSelected(false);
	r2.setSelected(false);
});

	

	btn.setOnAction( e->{

	if( !c1.isSelected() ){
	result2.setText("ENSURE THAT YOU ARE NOT A ROBOT");
	}
	else{
	result2.setText(" "); }

	if( txt1.getText().equals("admin") && pf1.getText().equals("123") && c1.isSelected() ){
	Stage stage1 = new Stage();
	stage.hide();
	Label l1 = new Label("WELCOME TO YOUR INSTAGRAM ! ");
	Label l2 = new Label("WRITE A MESSAGE FOR YOUR VIEWERS ! ");
	TextField t1 = new TextField();
	t1.setPromptText("ENTER YOUR MESSAGE HERE");
	Button b1 = new Button("Previous");
	b1.setOnAction(e1-> {
	stage1.hide();
	stage.show();
});
	Button b2 = new Button("Save");
	b2.setOnAction(e1-> {
	System.out.println("DATA SAVED"); 
});
	
	VBox v1 = new VBox(10,l1,l2,t1,b1,b2);
	Scene s1 = new Scene(v1,500,400);
	stage1.setTitle("INSTAGRAM");
	stage1.setScene(s1);
	stage1.show();	
}
	else if ( txt1.getText().isBlank() || pf1.getText().isBlank()){
	result.setText("WRITE USERNAME AND PASSWORD");}
	else{
	result.setText("LOGIN UNSUCCESSFUL");}



});

	HBox hb = new HBox(5,label1,txt1,r1,r2);
	HBox hb1 = new HBox(5,label2,pf1);
	VBox vb = new VBox(5,hb,hb1,btn,btn1,c1,result,result2);
	Scene scene = new Scene(vb,400,300);
	
	stage.setTitle("LOGIN SYSTEM");
	stage.setScene(scene);
	stage.show();
}
}
	
	
