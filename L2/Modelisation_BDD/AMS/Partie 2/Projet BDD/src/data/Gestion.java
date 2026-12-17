package data;

import java.sql.SQLException;
import java.util.HashMap;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

/**Classe permettant de gérer la base de donnée
 * 
 */
public class Gestion {
	
	/**Instance unique de la classe
	 * 
	 */
	private static Gestion GESTION;

	/** Méthode statique pour avoir l'instance unique de Gestion
	 * @return retourne le singleton de la classe
	 */
	public static Gestion getInstance() {
		if(GESTION == null) {
			GESTION = new Gestion();
		}
		return GESTION;
	}
	
	/**Constructeur privé de la classe
	 * 
	 */
	private Gestion() {
		
	}

	/**	Redéfinition de la méthode d'Objet pour ne pas cloner le singleton
	 * 
	 * @return retourne le singleton de la classe
	 */
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return GESTION;
	}

	/** renvoie la structure de la table, pour chaque nom de colonne on associe un fieldType
	 * @param table nom de la table
	 * @param display es ce que on doit l'afficher
	 * @return structure de la table
	 * @throws SQLException
	 */
	public HashMap<String, fieldType> structTable(String table, boolean display) throws SQLException {
		HashMap<String, fieldType> struct = new HashMap<>();
		try (Statement st = Main.CONN.conn.createStatement();
				ResultSet rs = st.executeQuery("SELECT * FROM " + table)) {

			ResultSetMetaData md = rs.getMetaData();
			for (int i = 1; i <= md.getColumnCount(); i++) {
				String nom = md.getColumnName(i);
				String type = md.getColumnTypeName(i);
				fieldType ft = switch (type) {
				case "serial" -> fieldType.INT4;
				case "int4" -> fieldType.INT4;
				case "varchar" -> fieldType.VARCHAR;
				case "date" -> fieldType.DATE;
				case "numeric" -> fieldType.NUMERIC;
				default -> throw new SQLException(type);
				};
				struct.put(nom, ft);
				if (display) System.out.println(nom + " : " + type);
			}
		}
		return struct;
	}

	/** affiche une table
	 * @param table nom de la table
	 * @throws SQLException
	 */
	public void displayTable(String table) throws SQLException {
		customSelectQuery("SELECT * FROM " + table);
	}

	/** execute n'importe quelle requete sql
	 * @param query requete sql
	 * @throws SQLException
	 */
	public void execute(String query) throws SQLException {
		try (Statement st = Main.CONN.conn.createStatement()) {
			st.executeUpdate(query);
		}
	}

	/** Insérer une nouvelle ligne dans une table
	 * @param data entrée de la table a insérer
	 * @param table nom de la table
	 * @throws SQLException
	 */
	public void insert(IData data, String table) throws SQLException {
		try {
			if (!data.check(structTable(table, false))) {
				throw new IllegalStateException(table);
			}
			execute("INSERT INTO " + table + " VALUES (" + data.getValues() + ")");
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	/** renvoie la premiere valeur de la premiere colonne de la table
	 * @param query requete sql
	 * @return premiere valeur de la premiere colonne de la table
	 * @throws SQLException
	 */
	public String selectQueryFirstResult(String query) throws SQLException {
		try (Statement st = Main.CONN.conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {
			return rs.next() ? rs.getString(1) : null;
		}
	}

	/** affiche le résultat d'une requete sql
	 * @param query requete sql
	 * @throws SQLException
	 */
	public void customSelectQuery(String query) throws SQLException {
		try (Statement st = Main.CONN.conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			// nom des colonnes
			ResultSetMetaData md = rs.getMetaData();
			for (int i = 1; i <= md.getColumnCount(); i++) {
				System.out.print(md.getColumnName(i) + " | ");
			}

			System.out.println();

			// lignes
			while (rs.next()) {
				for (int i = 1; i <= md.getColumnCount(); i++) {
					System.out.print(rs.getString(i) + " | ");
				}
				System.out.println();
			}
		}
	}

	/** renvoie la premiere valeur sous forme d'entier de la premiere colonne de la table
	 * @param query requete sql
	 * @return premiere valeur sous forme d'entier de la premiere colonne de la table
	 * @throws SQLException
	 */
	public int selectInt(String query) throws SQLException {
		return Integer.parseInt(selectQueryFirstResult(query).trim());
	}
}
