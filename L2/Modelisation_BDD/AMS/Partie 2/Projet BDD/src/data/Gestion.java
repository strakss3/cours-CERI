package data;

import java.sql.SQLException;
import java.util.HashMap;

public class Gestion {

	public HashMap<String, fieldType> structTable(String table, boolean display) throws SQLException {
		return null;
	}

	public void displayTable(String table) throws SQLException {

	}

	public void execute(String query) throws SQLException {

	}

	public void insert(IData data, String table) throws SQLException {

	}

	public String permetDavoirLeResultatViaUnSelect(String query) throws SQLException {
		return null;
	}

	public void permetDeFaireUnSelectSpecifique(String query) throws SQLException {

	}

	public int selectInt(String query) throws SQLException {
		return Integer.parseInt(permetDavoirLeResultatViaUnSelect(query).trim());
	}
}
