package ouiouipackage;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

import tablepackage.Adherant;

public abstract class Command {

	static HashMap<String, CommandCreator> MAP_COMMAND;

	static void generateHashMap() throws SQLException {
		MAP_COMMAND = new HashMap<String, CommandCreator>();
		MAP_COMMAND.put("HELP", scan -> help());
		MAP_COMMAND.put("CREATE CUSTOMER", scan -> Command.createCustomer(scan));
		MAP_COMMAND.put("CREATE COACH", scan -> Command.createCoach(scan));
		MAP_COMMAND.put("CHECK CUSTOMER", scan -> Command.checkCustomer(scan));
		MAP_COMMAND.put("CHECK COACH", scan -> Command.checkCoach(scan));
		MAP_COMMAND.put("BOOK SESSION", scan -> Command.bookSession(scan));
		MAP_COMMAND.put("CHECK SESSION", scan -> Command.checkSession(scan));
		MAP_COMMAND.put("CANCEL SESSION", scan -> Command.cancelSession(scan));
		MAP_COMMAND.put("LOAN ARTICLE", scan -> Command.loanArticle(scan));
		MAP_COMMAND.put("RETURN ARTICLE", scan -> Command.returnArticle(scan));
		MAP_COMMAND.put("QUIT", scan -> Command.quit());
	}

	static void help() {
		System.out.println("help");
	}

	static void createCustomer(Scanner scan) throws SQLException {
		System.out.print("Nom: ");
		String name = scan.next();
		System.out.print("Prenom: ");
		String lastName = scan.next();
		System.out.print("Adresse: ");
		String address = scan.next();
		System.out.print("Email: ");
		String email = scan.next();
		System.out.print("RIB: ");
		String rib = scan.next();
		System.out.print("Formule: ");
		int formule = Integer.parseInt(scan.nextLine());

		//A changer...
		Adherant a = new Adherant(0, name, lastName, address, email, rib, formule, LocalDate.now(), null, null);
		Gestion g = new Gestion();
		g.insert(a, "Adherant");
	}

	static void createCoach(Scanner scan) throws SQLException {
		System.out.println("createCoach");
	}

	static void checkCustomer(Scanner scan) throws SQLException {
		System.out.println("checkCustomer");
	}

	static void checkCoach(Scanner scan) throws SQLException {
		System.out.println("checkCoach");
	}

	static void bookSession(Scanner scan) throws SQLException {
		System.out.println("bookSession");
	}

	static void checkSession(Scanner scan) throws SQLException {
		System.out.println("bookSession");
	}

	static void cancelSession(Scanner scan) throws SQLException {
		System.out.println("bookSession");
	}

	static void loanArticle(Scanner scan) throws SQLException {
		System.out.println("loanArticle");
	}

	static void returnArticle(Scanner scan) throws SQLException {
		System.out.println("returnArticle");
	}

	static void quit() {
		System.out.println("Closing program...");
		Connexion.RUNNING = false;
	}
}
