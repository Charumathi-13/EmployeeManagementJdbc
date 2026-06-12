import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Updateemployee {
	public void update() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/It";
			String username = "root";
			String password = "12345";
			String Query = "update fullstack set name ='Charu P' where id = 101";
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.executeUpdate();
			con.close();
			System.out.println("Updated successfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Updateemployee obj = new Updateemployee();
		obj.update();
	}
}
