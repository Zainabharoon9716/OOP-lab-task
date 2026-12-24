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

public class EquipmentRentalApp extends Application {

    public void start(Stage stage){

	Rental rental = new Rental();
	Label label1 = new Label("Student Name ");
	TextField txt1 = new TextField();
	txt1.setPromptText("[ Enter Student Name ]");

	Label label2 = new Label("Registration Number ");
	TextField txt2 = new TextField();
	txt2.setPromptText("[ Enter registration number ]");

	Label result = new Label();

	Button btn1 = new Button("Next");

	btn1.setOnAction(e-> {
	
	if(txt1.getText().isEmpty() || txt2.getText().isEmpty() ) {
		result.setText("ENTER NAME OR REGISTRATION NUMBER");}
	
	else
		{rental.setstudentName(txt1.getText());
		System.out.println(rental.getstudentName());
		rental.setregistrationNumber(Integer.parseInt(txt2.getText()));
		System.out.println(rental.getregistrationNumber());
	
		Stage stage1 = new Stage();
		stage.hide();
		Label l1 = new Label("studentName " + rental.getstudentName());
		Label l2 = new Label(" regNo " + rental.getregistrationNumber());
		Label l3 = new Label("Rental inputs");
		Label l4 = new Label("Equipment Name");
		Label l5 = new Label("Daily Rate");
		Label l6 = new Label("Rental Days");
		TextField t1 = new TextField();
		t1.setPromptText("[ Enter Equipment ]");
				
				
		TextField t2 = new TextField();
		t2.setPromptText("[ Enter Rate ]");
		

		TextField t3 = new TextField();
		t3.setPromptText("[ Enter Days ]");
		
		Label l7 = new Label(" Rental Summary ");

		Button b = new Button("Calculate Rental");
		Button b1 = new Button("Back");
		Button b2 = new Button("Clear");
		Button b3 = new Button("Exit");
		Label equipment = new Label();

		Label days = new Label();
		Label rate = new Label();

		b.setOnAction( ee-> {
		rental.setequipmentName(t1.getText());
		rental.setdailyRate(Integer.parseInt(t2.getText()));
		rental.setrentalDays(Integer.parseInt(t3.getText()));

		equipment.setText("EquipmentName: " + rental.getequipmentName() + " ");

		days.setText("RentalDays: " + rental.getrentalDays() + " ");

		rate.setText("DailyRate: " + rental.getdailyRate());


	
});

		b1.setOnAction(e1-> {
		stage1.hide();
		stage.show(); });

		b2.setOnAction(e2 -> {
		t1.clear();
		t2.clear();
		t3.clear(); 
		equipment.setText(" ");
		days.setText(" ");
		rate.setText(" ");
	});

		b3.setOnAction(e3-> {
		stage1.close();
		stage.close(); });

		HBox h = new HBox(10,l1,l2);
		HBox h1 = new HBox(300,l3,l7);
		HBox h2 = new HBox(5,l4,t1);
		HBox right = new HBox(125,h2,equipment);
		HBox row3 = new HBox(right,days,rate);
		HBox h3 = new HBox(5,l5,t2);
		HBox h4 = new HBox(5,l6,t3);
		HBox h6 = new HBox(5,b,b1,b2,b3);

		VBox v1 = new VBox(10,h,h1,row3,h3,h4,h6);

		Scene scn = new Scene(v1,600,500);

		stage1.setTitle("Form 2-Rental Details ");
		stage1.setScene(scn);
		stage1.show();	
}
	
	});

	HBox hb1 = new HBox(35,label1,txt1);
	HBox hb2 = new HBox(10,label2,txt2);
	HBox hb3 = new HBox(15,result,btn1);

	VBox vb1 = new VBox(20,hb1,hb2,hb3);

	Scene scene = new Scene(vb1,400,300);

	stage.setTitle("Form 1-Student Details");
	stage.setScene(scene);
	stage.show();
}

public static void main(String[] args){

	launch(args);

}
}





	 
