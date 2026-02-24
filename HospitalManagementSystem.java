package hms;
import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
	private static final String url="jdbc:mysql://localhost:3306/hms";
	private static final String username="root";
	private static final String password="Sindhu@5cl";

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		Scanner scanner=new Scanner(System.in);
		try {
			Connection connection=DriverManager.getConnection(url,username,password);
			Patient patient=new Patient(connection,scanner);
			Doctor doctor=new Doctor(connection);
		    while(true) {
		    	System.out.println("Hospital Management System");
		    	System.out.println("1.Add Patient");
		    	System.out.println("2.View Patient");
		    	System.out.println("3.View Doctor");
		    	System.out.println("4.Book Appoinment");
		    	
		    	System.out.println("please Enter Your Choice");
		    	int choice=scanner.nextInt();
		    	switch(choice) {
		    	case 1:
		    		patient.addPatient();
		    		System.out.println();
		    		break;
		    	case 2:
		    		patient.viewPatients();
		    		System.out.println();
		    		break;
		    	case 3:
		    		doctor.viewDoctors();
		    		System.out.println();
		    		break;
		    	case 4:
		    		bookAppointments(patient,doctor,connection,scanner);
		    		System.out.println();
		    		break;
		    	case 5:
		    		System.out.println(":THANK YOU! FOR USING HOSPITAL MANAGEMENT SYSTEM!!");
		    		return;
		    	default:
		    		System.out.println("please enter valid input");
		    		break;
		    			
		    	}
		    }
		}catch(SQLException e) {
			e.printStackTrace();
		}
	
		
	}
	public static void bookAppointments(Patient patient,Doctor doctor,Connection connection,Scanner scanner) {
		System.out.println("please enter Patient ID");
		int patientId=scanner.nextInt();
		System.out.println("pleace enter Doctor Id");
		int doctorId=scanner.nextInt();
		System.out.println("please enter Appointment Date(YYYY-MM-DD):");
		String appointmentDate=scanner.next();
		if(patient.getPatientByID(patientId) && doctor.getDoctorByID(doctorId)) {
			if(checkDoctorAvailability(doctorId,appointmentDate,connection)) {
				String appointmentQuery="INSERT INTO appointments(patients_id,doctor_id,appointment_date) values(?,?,?)";
				try {
					PreparedStatement preparedStatement=connection.prepareStatement(appointmentQuery);
					preparedStatement.setInt(1,patientId);
					preparedStatement.setInt(2,doctorId);
					preparedStatement.setString(3,appointmentDate);
					int rowsAffected=preparedStatement.executeUpdate();
					if(rowsAffected>0) {
						System.out.println("appointment Booked");
					}else {
						System.out.println("appointment could not be booked");
					}
				}catch(SQLException e) {
					e.printStackTrace();
				}
				
			}else {
				System.out.println("doctor not available on this date!!");
	       }
		}else {
				System.out.println("either doctor or patient doesn't exits!!!");
			}
		}
	public static boolean checkDoctorAvailability(int doctorId,String appointmentDate,Connection connection) {
		//Count(*):getting the rows which matches the particular criteria
		String query="SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, doctorId);
			preparedStatement.setString(2,appointmentDate);
			ResultSet resultset=preparedStatement.executeQuery();
			if(resultset.next()) {
				int count=resultset.getInt(1);
				if(count == 0) {
					
						return true;
					}
					else {
						return false;
					}
				}
			
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
		return false;
	}
}


