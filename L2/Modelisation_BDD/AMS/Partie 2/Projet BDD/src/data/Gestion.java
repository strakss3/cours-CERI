package data;

import java.sql.SQLException;
import java.util.HashMap;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class Gestion {
	
	private static Gestion GESTION;

	
	public static Gestion getInstance() {
		if(GESTION == null) {
			GESTION = new Gestion();
		}
		return GESTION;
	}
	
	private Gestion() {
		
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return GESTION;
	}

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

	public void displayTable(String table) throws SQLException {
		customSelectQuery("SELECT * FROM " + table);
	}

	public void execute(String query) throws SQLException {
		try (Statement st = Main.CONN.conn.createStatement()) {
			st.executeUpdate(query);
		}
	}

	public void insert(IData data, String table) throws SQLException {
		try {
			if (!data.check(structTable(table, false))) {
				System.err.println(structTable(table, false));
				throw new IllegalStateException(table);
			}
			execute("INSERT INTO " + table + " VALUES (" + data.getValues() + ")");
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public String selectQueryFirstResult(String query) throws SQLException {
		try (Statement st = Main.CONN.conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {
			return rs.next() ? rs.getString(1) : null;
		}
	}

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

	public int selectInt(String query) throws SQLException {
		return Integer.parseInt(selectQueryFirstResult(query).trim());
	}
}
