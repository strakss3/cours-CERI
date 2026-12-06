import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class Connexion {

	public static void main(String[] args) {

		String url = "jdbc:postgresql://pedago.univ-avignon.fr:5432/etd";
		String user = "uapv2601474";
		String password = "kw0gYO";

		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			
			System.out.println("---| SELECT |---");
			try(PreparedStatement st = conn.prepareStatement("SELECT * FROM ville")) {
				ResultSetMetaData md = st.getMetaData();
				ResultSet rs = st.executeQuery();
				for(int i = 1 ; i < md.getColumnCount() ; i++) {
					System.out.print(md.getColumnName(i) + " | ");
				}
				System.out.println();			
				while (rs.next()) {
					for(int i = 1 ; i < md.getColumnCount() ; i++) {
						System.out.print(rs.getString(i) + " | ");
					}
					System.out.println();
				}
				rs.close();
			}
			System.out.println();
			
			
			
//			System.out.println("---| DELETE |---");
//			try(PreparedStatement st = conn.prepareStatement("DELETE FROM ville WHERE anom = 'Carpentras'")) {
//				st.executeUpdate();
//			}
//			System.out.println();
//			
//			
//			System.out.println("---| UPDATE |---");
//			try(PreparedStatement st = conn.prepareStatement("UPDATE ville SET ")) {
//				st.executeUpdate();
//			}

			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}