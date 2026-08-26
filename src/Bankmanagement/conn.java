package Bankmanagement;
import java.sql.*;

public class conn {
	Connection c;
	Statement s ;
	public conn() {
		try {
			c=DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem" , "root","Sidhidang@14821");
			s=c.createStatement();
		}catch(Exception e) {
			System.out.println(e);
		}
	}
}
