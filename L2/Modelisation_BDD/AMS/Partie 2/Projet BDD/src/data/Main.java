package data;

import java.sql.SQLException;
import java.util.Scanner;

/** classe principale
 * 
 */
public class Main {

	/** Entrée utilisateur
	 * 
	 */
	static Scanner SCAN;
	/** connexion a la base de donnes
	 * 
	 */
	static Connexion CONN;
	/** variable permettant d'executer des requêtes sql
	 * 
	 */
	static Gestion GESTION;
	/** Gère la boucle principale du programme
	 * 
	 */
	static boolean RUNNING;
	
	/** point d'entree du projet
	 * @param args arguments du programme
	 */
	public static void main(String[] args) {
		
		try {
			SCAN = new Scanner(System.in);
			CONN = Connexion.getInstance();
			GESTION = Gestion.getInstance();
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
					else throw new Exception("Commande inconnue. Essayer HELP...");
				}
				catch(Exception e) {
					System.err.println(e.getMessage());
				}
			}
			CONN.conn.close();
			SCAN.close();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}