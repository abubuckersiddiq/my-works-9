package game_collection;

import java.sql.*;

public class fetch_data {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");
			Statement s = c.createStatement();
			
			ResultSet re = s.executeQuery("select * from info");
			
			while(re.next())
			{
				int id = re.getInt(1);
				String Name = re.getString(2);
				int Rating = re.getInt(3);
				int Price = re.getInt(4);
					System.out.println("id ="+ id);
					System.out.println("Name ="+ Name);
					System.out.println("Rating ="+ Rating);
					System.out.println("Price = "+Price);
								
					System.out.println("----------------------------------");
				
			
			}
				
			
			
			
		}
		catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			}
		}
}
