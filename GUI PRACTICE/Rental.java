public class Rental{
	private String studentName;
	private String equipmentName;
	private int rentalDays;
	private int dailyRate;
	private int registrationNumber;

	public String getstudentName(){
		return studentName;}

	public int getregistrationNumber(){
		return registrationNumber;}

	public String getequipmentName(){
		return equipmentName;} 

	public int getrentalDays(){
		return rentalDays ;}

	public int getdailyRate(){
		return dailyRate;}

	public void setstudentName(String studentName){
		 this.studentName = studentName;}
	
	public void setequipmentName(String equipmentName){
		 this.equipmentName = equipmentName;}

	public void setregistrationNumber(int registrationNumber){
		 this.registrationNumber = registrationNumber;}

	public void setrentalDays(int rentalDays){
		 this.rentalDays = rentalDays;}

	public void setdailyRate(int dailyRate){
		 this.dailyRate = dailyRate;}
	}
