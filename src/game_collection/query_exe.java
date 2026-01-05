package game_collection;
import java.sql.*;
public class query_exe {
	public static void main(String[] args) {
		//step1:
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");
			
			Statement s =c.createStatement();
			ResultSet rs= s.executeQuery("select * from info");
//		NOTE: 	determine how many rows is inside the database
//			if row is presenet print true nor false
			
//					NEW SCHOOL
			int count = 0;
			while(rs.next()) {
//				System.out.println(rs.next());
				count++;
			}
			System.out.println("total row:"+count);

			
			}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
