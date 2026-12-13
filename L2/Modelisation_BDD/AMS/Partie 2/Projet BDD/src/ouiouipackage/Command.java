package ouiouipackage;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

import tablepackage.Adherant;
import tablepackage.Coach;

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
		
		//Faire le SELECT pour voir les formules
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
		
		//Faire le SELECT pour voir les habilitations
		
		//Faire la liste des halibitations
		//Faire l'autre nouvelle entrée pour la DM coach ->-> habilitation
		
		Coach newEntry = new Coach();
		Connexion.GESTION.insert(newEntry, "Coach");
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
