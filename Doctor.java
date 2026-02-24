package hms;
import java.sql.*;


public class Doctor {
	private Connection connection;
	
	public Doctor(Connection connection)
	{
		this.connection=connection;
		

}
	public void viewDoctors()
	{
		String query="select * from Doctors";
		try {
			  PreparedStatement preparedStatement=connection.prepareStatement(query);
			  ResultSet resultset=preparedStatement.executeQuery();
			  System.out.println("Doctors: ");
			  System.out.println("+-----------+---------------------+----------------+");
			  System.out.println("|Doctor ID  | Name                |Specilization   |");
			  System.out.println("+-----------+---------------------+----------------+");
			  while(resultset.next()) {
				  int id=resultset.getInt("id");
				  String name=resultset.getString("name");
			      String specilization =resultset.getString("Specilization");
			      
			      System.out.printf("|%11s|%-22s|%-9s|\n",id,name,specilization);
			      System.out.println("+-------------+---------------------+------+--------+");
			      
			  }
			  
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public boolean getDoctorByID(int id) {
		String query="select *from Doctors where Id=?";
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

	
