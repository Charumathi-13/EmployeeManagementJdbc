import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Deleteemployee {
	public void delete() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/It";
			String username = "root";
			String password = "12345";
			String Query = "delete from fullstack where id = 101";
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.executeUpdate();
			con.close();
			System.out.println("Deleted successfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Deleteemployee obj = new Deleteemployee();
		obj.delete();
	}
}
