package ouiouipackage;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.HashMap;
import java.util.Scanner;

public class Connexion {

	static String URL = "jdbc:postgresql://pedago.univ-avignon.fr:5432/etd";
	static String USER = "uapv2601474";
	static String PASSWORD = "kw0gYO";
	static boolean RUNNING;
	
	public static void main(String[] args) {
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

			Command.generateHashMap();
			Scanner scan = new Scanner(System.in);
			String input;
			RUNNING = true;
			
			while(RUNNING) {
				try {
					System.out.print(">");
					input = scan.nextLine().trim().toUpperCase();
					if(input.isEmpty()) continue;
					CommandCreator command = Command.MAP_COMMAND.get(input);
					if(command != null) command.run(scan);
					else throw new ProgramError("Commande inconnue. Essayer HELP...");
				}
				catch(Exception e) {
					System.err.println(e.getMessage());
				}
			}
			conn.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}