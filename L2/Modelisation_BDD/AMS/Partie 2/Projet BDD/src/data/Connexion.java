package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
	
	Connection conn;
	private static Connexion CONN;

	public static Connexion getInstance() throws ClassNotFoundException, SQLException {
		if(CONN == null) {
			CONN = new Connexion();
		}
		return CONN;
	}
	
	private Connexion() throws ClassNotFoundException, SQLException {
		String url = "jdbc:postgresql://pedago.univ-avignon.fr:5432/etd";
		System.out.print("User: ");
		String user = Main.SCAN.nextLine();
		System.out.print("Password: ");
		String password = Main.SCAN.nextLine();
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(url, user, password);
		System.out.println("--- Connected to databse ---");
		System.out.println();
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return CONN;
	}
}