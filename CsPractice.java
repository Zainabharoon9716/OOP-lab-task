import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;


public class CsPractice extends Application {

		public void start(Stage stage){

		Label Lbl1 = new Label("Job ID");
		Label Lbl2 = new Label("Document Name");
		Label Lbl3 = new Label("Pages");
		Label Lbl4 = new Label("Print Type");


		TextField txt1 = new TextField();
		TextField txt2 = new TextField();
		TextField txt3 = new TextField();

        ComboBox<String> combo = new ComboBox<>();
        combo.getItems().addAll("B&W", "Colour");
        
	Label lb5 = new Label("Connection : B&W / Colour ");
	Label result = new Label();

	Button btn1 = new Button("Add Job");
	Button btn2 = new Button("View Jobs");
	Label result2 = new Label();

	btn1.setOnAction( e-> {
		if ( txt1.getText().isEmpty() || txt2.getText().isEmpty() || txt3.getText().isEmpty() || combo.getValue() == null ){

			result.setText("ENSURE NOTHING IS EMPTY!"); }

		else
	
		{ 

		try{
		FileWriter fw = new FileWriter("JOB.txt");
		  BufferedWriter bf = new BufferedWriter(fw);
		  bf.write("Job ID : " + txt1.getText() );
		  bf.newLine();

		bf.write("Document Name : " + txt2.getText() );
		  bf.newLine();

		bf.write("Pages : " + txt3.getText() );
		  bf.newLine();

		bf.write("Print Type : " + combo.getValue() );
		  bf.newLine();
		
		bf.close(); }

   		catch(IOException ex){
		result2.setText("ERROR WRITING  FILE");
		}
}
});

		TextArea ta = new TextArea();
		ta.setPrefRowCount(2);
		ta.setText("Status : Ready to add Job !");

		btn2.setOnAction( e-> {
		stage.hide();

		Stage stage1 = new Stage();	
		
		Label l1 = new Label("Minimum charge (RS) : ");

		TextField t1 = new TextField();
		Button b1 = new Button("Filter");
		Button b2 = new Button("Show All");

		TextArea ta1 = new TextArea();
		ta1.setPrefRowCount(5);
		
		Label l2 = new Label("Displayed Jobs");
		Label l3 = new Label("Total");

		Button b3 = new Button("Back");

		b3.setOnAction(e1-> {
		stage1.hide();
		stage.show();
});

		
		Button b4 = new Button("Save Records");
		Button b5 = new Button("Load Records");
		
		b5.setOnAction( e2-> {

		String read;
		String data = "";
	
try{
		 FileReader fr = new FileReader("JOB.txt");
		  BufferedReader br = new BufferedReader(fr);
		while( (read = br.readLine()) != null ){  
		data = data + read + " " + "| ";
		ta1.setText(data); }
		ta1.setEditable(false);
		
		br.close();
		}		
		catch(IOException ex){
		ta.setText("ERROR READING FILE");}

});

		TextArea ta2 = new TextArea();
		ta2.setPrefRowCount(3);
		ta2.setText("Status : Filter Applied ");

		HBox h1 = new HBox(20,l1,t1);
		HBox h2 = new HBox(10,h1,b1);
		HBox h3 = new HBox(5,h2,b2);
		HBox h5 = new HBox(20,b3,b4,b5);

		VBox v1 = new VBox(15,h3,ta1);

		HBox h4 = new HBox(60,l2,l3);

		VBox v2 = new VBox(10,v1,h4,h5,ta2);

		Scene scene1 = new Scene(v2,600,500);
		
		stage1.setTitle("Form 2 : Print Job Records ");
		stage1.setScene(scene1);
		stage1.show();			
 });

		HBox hb1 = new HBox(30,Lbl1,txt1);
		HBox hb2 = new HBox(15,Lbl2,txt2);
		HBox hb3 = new HBox(30,Lbl3,txt3);
		HBox hb4 = new HBox(30,Lbl4,combo);
		HBox hb5 = new HBox(30,btn1,btn2);


		VBox vb1 = new VBox(15,hb1,hb2,hb3,hb4,hb5,result,result2,ta);

		Scene scene = new Scene(vb1,500,400);
	
		stage.setTitle("Form 1 : Register Print Job ");
		stage.setScene(scene);
		stage.show();
}


public static void main(String[] args){

		launch(args);

}
}

		