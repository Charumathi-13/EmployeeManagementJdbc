import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Insertemployee {
	public void insert() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/It";
			String username = "root";
			String password = "12345";
			String Query = "insert into fullstack values(?,?,?)";
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.setInt(1, 105);
			pst.setString(2, "Vihaan");
			pst.setString(3, "Java");
			pst.executeUpdate();
			con.close();
			System.out.println("Inserted successfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Insertemployee obj = new Insertemployee();
		obj.insert();
	}
}
