package hms;
import java.sql.*;
import java.util.Scanner;


public class Patient {
	private Connection connection;
	private Scanner scanner;
	public Patient(Connection connection,Scanner scanner)
	{
		this.connection=connection;
		this.scanner=scanner;
	}
	public void addPatient() {
		System.out.println("enter patient's name");
		String name=scanner.next();
		System.out.println("enter patient's Age");
		int age=scanner.nextInt();
		System.out.println("enter patient's gender");
		String gender=scanner.next();
		try {
			String Query="insert into patients(name,age,gender) value (?,?,?)";
			PreparedStatement preparedStatement=connection.prepareStatement(Query);
			preparedStatement.setString(1,name);
			preparedStatement.setInt(2,age);
			preparedStatement.setString(3,gender);
			int affectedRows =preparedStatement.executeUpdate();
			if(affectedRows>0) {
				System.out.println("patient added successfully");
			}else {
				System.out.println("failed to add patient!!");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	//method to viewPatients
	public void viewPatients()
	{
		String query="select * from patients";
		try {
			  PreparedStatement preparedStatement=connection.prepareStatement(query);
			  ResultSet resultset=preparedStatement.executeQuery();
			  System.out.println("Ptients: ");
			  System.out.println("+-----------+----------------------+-------+---------+");
			  System.out.println("|Patient ID | Name                 |Age    | Gender  |");
			  System.out.println("+-----------+----------------------+-------+---------+");
			  while(resultset.next()) {
				  int id=resultset.getInt("id");
				  String name=resultset.getString("name");
			      int age =resultset.getInt("age");
			      String gender =resultset.getString("gender");
			      System.out.printf("|%11s|%-22s|%-7s|%-9s|\n",id,name,age,gender);
			      System.out.println("+-------------+---------------------+------+--------+");
			      
			  }
			  
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public boolean getPatientByID(int id) {
		String query="select *from patients where Id=?";
		try {
			PreparedStatement preparedstatement=connection.prepareStatement(query);
			preparedstatement.setInt(1, id);
			ResultSet resultset=preparedstatement.executeQuery();
			if(resultset.next()) {
				return true;
			}else {
				return false;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}return false;
	}

}
