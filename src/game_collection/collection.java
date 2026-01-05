package game_collection;
import java.util.*;
import java.sql.*;
public class collection {
	
	              				 //GAME DATABASE INFO TABLE   TABLE CREATION  
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		 Connection c = null;
		System.out.print("Enter the Game ID:");
		int ID = Integer.parseInt(sidd.nextLine());
		
		System.out.print("Enter the Game Name");
		String Name = sidd.nextLine();

		System.out.print("Enter the Game Rating:");
		int Rating = Integer.parseInt(sidd.nextLine());
		
		System.out.print("Enter price");
		int price = Integer.parseInt(sidd.nextLine());
		
		
		try {
			//step1
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 
			 
			 //step 2:
			 
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");
			 
				 
			 //step 3:
			 PreparedStatement ps = c.prepareStatement("INSERT INTO info ( ID , Name, Rating, Price) VALUES(?,?,?,?)");
			 ps.setInt(1,ID);
			 ps.setString(2,Name);
			 ps.setInt(3,Rating);
			 ps.setInt(4,price);
			 
			 //step 4:
			 ps.executeUpdate();
			 System.out.println("data saved");
			 
		}
		catch(ClassNotFoundException| SQLException e)
		{
			e.printStackTrace();
			
		}
		
		
		finally {
			try {
				if(c != null)
				{
					c.close();
				}
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
		
		
