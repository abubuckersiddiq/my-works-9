package game_collection;
import java.util.*;
import java.sql.*;


public class fetch_by_ID {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter an ID");
		int id = sidd.nextInt();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");
			
			PreparedStatement ps = c.prepareStatement("select * from info where ID = ?");
			ps.setInt(1, id);
			ResultSet re = ps.executeQuery();
			
			if(re.next())
			{
				
				 int ID  = re.getInt(1);
				 String Name = re.getString(2);
				 int Rating = re.getInt("Rating");
				 int Price = re.getInt(4);
				 
						System.out.println("Id ="+ ID);
						System.out.println("Name ="+ Name);
						System.out.println("Rating ="+ Rating);
						System.out.println("Price = "+Price);
									
						System.out.println("----------------------------------");
				 
				
			}
			
			
			
		}
		catch ( ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

}
