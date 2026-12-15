package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
	
	Connection conn;

	public Connexion() throws ClassNotFoundException, SQLException {
		String url = "jdbc:postgresql://pedago.univ-avignon.fr:5432/etd";
		String user = "uapv2601474";
		String password= "kw0gYO";
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(url, user, password);
	}
}
