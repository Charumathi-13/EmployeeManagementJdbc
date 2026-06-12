import java.sql.*;

public class Transaction {
	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/It";
		String username = "root";
		String password = "12345";
		String Query = "insert into fullstack values(?,?,?)";
		String Query1 = "update fullstack set name = 'Prici' where id = 106";
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			con.setAutoCommit(false);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.setInt(1, 106);
			pst.setString(2, "Pricilla");
			pst.setString(3, "Java");
			pst.executeUpdate();
			PreparedStatement pst1 = con.prepareStatement(Query1);
			pst1.executeUpdate();
			con.commit();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
