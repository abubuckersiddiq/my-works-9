package game_collection;
import java.sql.*;
import java.util.*;
public class collection_updation {
	
		//													TABLE CREATION IS DONE BEFORE NOW TABLE UPDATION 
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.print("Enter the Game ID:");
		int ID = Integer.parseInt(sidd.nextLine());
		
		System.out.print("Enter the Game Name");
		String Name = sidd.nextLine();

		
		System.out.print("Enter the Game Rating:");
		int Rating = Integer.parseInt(sidd.nextLine());
		
		System.out.print("Enter price");
		int price = Integer.parseInt(sidd.nextLine());
		
		//step 1:
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			
			//step 2:
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");
			
			
			//step 3:
												       //   		         1			 2           3            4
			PreparedStatement ps = c.prepareStatement("Update info set Name = ? ,Rating = ? , price = ? where ID = ?");
			ps.setInt(4,ID);
			ps.setString(1, Name);
			ps.setInt(3, price);
			ps.setInt(2, Rating);
			 ps.executeUpdate();
			 
			 System.out.println("Updated");
				 
		}catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
	}

}
