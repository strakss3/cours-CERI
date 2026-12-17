package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** permet de se connecter a la base de donnes postgresql en utilisant jdbc
 * 
 */
public class Connexion {
	
	/** connexion a la base de donnees
	 * 
	 */
	Connection conn;
	/**attribut stoquant l'instance unique de Connexion
	 * 
	 */
	private static Connexion CONN;

	/**Méthode statique pour avoir l'instance unique de Connexion
	 * 
	 * @return retourne le singleton de la classe
	 * @throws ClassNotFoundException quand le driver n'est pas trouvé
	 * @throws SQLException quand il y a une erreur dans la connexion
	 */
	public static Connexion getInstance() throws ClassNotFoundException, SQLException {
		if(CONN == null) {
			CONN = new Connexion();
		}
		return CONN;
	}

	/** initialise la connexion
	 * @throws ClassNotFoundException quand le driver n'est pas trouvé
	 * @throws SQLException quand il y a une erreur dans la connexion
	 */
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

	/**	Redéfinition de la méthode d'Objet pour ne pas cloner le singleton
	 * 
	 * @return retourne le singleton de la classe
	 */
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return CONN;
	}
}