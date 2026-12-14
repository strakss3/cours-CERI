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
	static Scanner SCAN;
	static Connection CONN;
	static Gestion GESTION;
	static boolean RUNNING;
	
	public static void main(String[] args) {
		
		try {
			Class.forName("org.postgresql.Driver");
			CONN = DriverManager.getConnection(URL, USER, PASSWORD);
			SCAN = new Scanner(System.in);
			GESTION = new Gestion();
			RUNNING = true;
			Command.generateHashMap();
			String input;
			
			while(RUNNING) {
				try {
					System.out.print(">");
					input = SCAN.nextLine().trim().toUpperCase();
					if(input.isEmpty()) continue;
					CommandCreator command = Command.MAP_COMMAND.get(input);
					if(command != null) command.run();
					else throw new ProgramError("Commande inconnue. Essayer HELP...");
				}
				catch(Exception e) {
					System.err.println(e.getMessage());
				}
			}
			CONN.close();
			SCAN.close();			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}