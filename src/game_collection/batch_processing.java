package game_collection;
import java.sql.*;
import java.sql.DriverManager;
import java.util.Scanner;
public class batch_processing {
//	meaning : Rather than forwarding data row by row from jdbc to database 
//	well send a batch of data directly from jdbc to databaes which is known as BatchProcessing 
	public static void main(String[] args) {

	Scanner sc = new Scanner (System.in);
	System.out.println("Enter count");
	int count = sc.nextInt();

	Connection c = null;

	try {

	Class.forName("com.mysql.cj.jdbc.Driver");

	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/games","root","root");

	PreparedStatement ps = c.prepareStatement("insert into info values (?,?,?,?)") ;

	for (int i =1; i<=count; i++) {

	System.out.println("Enter id");
	int id = Integer.parseInt(sc.nextLine());

	System.out.println("Enter Name");
	sc.nextLine();
	String name = sc.nextLine();

	System.out.println("Enter Rating");
	int Rating = sc.nextInt();

	System.out.println("Enter Price");
	String Price = sc.next();

//	System.out.println("Enter maritalstatus");
//	String maritalstatus = sc.next();
//
//	System.out.println("Enter Salary");
//	double sal = sc.nextDouble();

	ps.setInt(1,  id);
	ps.setString(2,  name);
	ps.setInt(3, Rating);
	ps.setString(4, Price);
//	ps.setString(5, maritalstatus);
//	ps.setDouble(6, sal);


	ps.addBatch();


	}

	ps.executeBatch();

	System.out.println("Data inserted");
	}catch (ClassNotFoundException | SQLException e) {
	e.printStackTrace();
	System.out.println("catch block");
	}finally {
	try {
	if (c !=null) {
	c.close();
	}
	}catch (SQLException e) {
	e.printStackTrace();
	}
	}
	}
}


