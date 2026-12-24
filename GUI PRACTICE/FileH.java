import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;


public class FileH extends Application {

		public void start(Stage stage){

		Label lb1 = new Label("Name : ");
		TextField txt1 = new TextField();
		txt1.setPromptText("ENTER NAME");

		Label lb2 = new Label("Registration Number : ");
		TextField txt2 = new TextField();
		txt2.setPromptText("ENTER NUMBER");

		Label lb3 = new Label();

		Label lb4 = new Label();

		Button btn1 = new Button("SAVE");
		 btn1.setOnAction( e-> {
		try{
		
		FileWriter fw = new FileWriter("student.txt",true);
		BufferedWriter bf = new BufferedWriter(fw);
		bf.write("Name : " + txt1.getText());
		bf.newLine();
		bf.write("Registration Number : " + txt2.getText());
		bf.newLine();
		bf.close();
		lb3.setText("FILE SAVED SUCCESSFULLY!");
	}
		catch(IOException ex){
		lb3.setText("ERROR SAVING FILE");}	

 });

		TextArea ta = new TextArea("File data will appear here!");

		Button btn2 = new Button("READ FILE");
		btn2.setOnAction(e-> {
		try{
		FileReader fr = new FileReader("student.txt");
		BufferedReader br = new BufferedReader(fr);
	
		String line;
		String data = "";
	
		while((line = br.readLine()) != null ){
		data = data + line + "\n"; }
		ta.setText(data);		
			
		br.close();
		ta.setEditable(false); }

		catch(IOException ex){
		ta.setText("ERROR READING FILE! ");}
});

		
		

		HBox hb1 = new HBox(50,lb1,txt1);
		HBox hb2 = new HBox(15,lb2,txt2);
		VBox vb1 = new VBox(10,hb1,hb2,btn1,btn2,ta);

		Scene scene = new Scene(vb1,400,300);
		stage.setTitle("FILE HANDLING");
		stage.setScene(scene);
		stage.show();

		}


	public static void main(String[] args){
		launch(args);
}}
