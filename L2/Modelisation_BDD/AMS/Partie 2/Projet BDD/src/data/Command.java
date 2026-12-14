package ouiouipackage;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

import tablepackage.Adherant;
import tablepackage.Coach;
import tablepackage.HabilitationCoach;

public abstract class Command {

	static HashMap<String, CommandCreator> MAP_COMMAND;

	static void generateHashMap() throws SQLException {
		MAP_COMMAND = new HashMap<String, CommandCreator>();
		MAP_COMMAND.put("HELP", Command::help);
		MAP_COMMAND.put("CREATE CUSTOMER", Command::createCustomer);
		MAP_COMMAND.put("CREATE COACH", Command::createCoach);
		MAP_COMMAND.put("CHECK CUSTOMER", Command::checkCustomer);
		MAP_COMMAND.put("CHECK COACH", Command::checkCoach);
		MAP_COMMAND.put("BOOK SESSION", Command::bookSession);
		MAP_COMMAND.put("CHECK SESSION", Command::checkSession);
		MAP_COMMAND.put("CANCEL SESSION", Command::cancelSession);
		MAP_COMMAND.put("LOAN ARTICLE", Command::loanArticle);
		MAP_COMMAND.put("RETURN ARTICLE", Command::returnArticle);
		MAP_COMMAND.put("QUIT", Command::quit);
	}

	static void help() {
		System.out.println("help");
	}

	static void createCustomer() throws SQLException, NumberFormatException {
		System.out.print("Nom: ");
		String name = Connexion.SCAN.nextLine();
		System.out.print("Prenom: ");
		String lastName = Connexion.SCAN.nextLine();
		System.out.print("Adresse: ");
		String address = Connexion.SCAN.nextLine();
		System.out.print("Email: ");
		String email = Connexion.SCAN.nextLine();
		System.out.print("RIB: ");
		String rib = Connexion.SCAN.nextLine();
		
		System.out.println("Liste des formules:");
		Connexion.GESTION.displayTable("Formule");
		
		System.out.print("Formule: ");
		int formule = Integer.parseInt(Connexion.SCAN.nextLine());

		Adherant newEntry = new Adherant(0, name, lastName, address, email, rib, formule, LocalDate.now(), null, null);
		Connexion.GESTION.insert(newEntry, "Adherant");
	}

	static void createCoach() throws SQLException {
		System.out.print("Nom: ");
		String name = Connexion.SCAN.nextLine();
		System.out.print("Prenom: ");
		String lastName = Connexion.SCAN.nextLine();
		
		System.out.println("Liste des habilitations déjà existantes:");
		Connexion.GESTION.execute("SELECT DISTINCT habilitaion FROM Habilitation_coach ORDER BY habilitation;");

		System.out.println("Habilitations:");
		String[] habilitationArray = Connexion.SCAN.nextLine().split(" ");
		
		Coach newEntry = new Coach(0, name, lastName);
		Connexion.GESTION.insert(newEntry, "Coach");
	
		int idCoach = 0;	//trouver un moyen d'avoir l'id du coach
		
		for(String habilitation : habilitationArray) {
			Connexion.GESTION.insert(new HabilitationCoach(idCoach, habilitation), "Habilitation_coach");
		}
	}

	static void checkCustomer() throws SQLException {
		System.out.println("checkCustomer");
	}

	static void checkCoach() throws SQLException {
		System.out.println("checkCoach");
	}

	static void bookSession() throws SQLException {
		System.out.println("bookSession");
	}

	static void checkSession() throws SQLException {
		System.out.println("bookSession");
	}

	static void cancelSession() throws SQLException {
		System.out.println("bookSession");
	}

	static void loanArticle() throws SQLException {
		System.out.println("loanArticle");
	}

	static void returnArticle() throws SQLException {
		System.out.println("returnArticle");
	}

	static void quit() {
		System.out.println("Closing program...");
		Connexion.RUNNING = false;
	}
}
