package data;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import tablepackage.*;

@FunctionalInterface
interface CommandCreator {
	void run() throws SQLException;
}

public abstract class Command {

	static HashMap<String, CommandCreator> MAP_COMMAND;

	static void generateHashMap() throws SQLException {
		MAP_COMMAND = new HashMap<String, CommandCreator>();
		MAP_COMMAND.put("HELP", Command::help);
		MAP_COMMAND.put("CREATE CUSTOMER", Command::createCustomer);
		MAP_COMMAND.put("CREATE COACH", Command::createCoach);
		MAP_COMMAND.put("CHECK CUSTOMER", Command::checkCustomer);
		MAP_COMMAND.put("CHECK COACH", Command::checkCoach);
		MAP_COMMAND.put("CREATE SESSION", Command::createSession);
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
		System.out.print("Mot de passe: ");
		String password = Connexion.SCAN.nextLine();

		Login newEntry1 = new Login(email, password, "Adherant");
		Connexion.GESTION.insert(newEntry1, "Login");
		Adherant newEntry2 = new Adherant(0, name, lastName, address, email, rib, formule, LocalDate.now(), null, null);
		Connexion.GESTION.insert(newEntry2, "Adherant");
		System.out.println("Adherant ajouté dans la base de donnée");
	}

	static void createCoach() throws SQLException {
		System.out.print("Nom: ");
		String name = Connexion.SCAN.nextLine();
		System.out.print("Prenom: ");
		String lastName = Connexion.SCAN.nextLine();
		String idCoach = name + "." + lastName;
		System.out.println("Liste des habilitations déjà existantes:");
		Connexion.GESTION.execute("SELECT DISTINCT habilitaion FROM Habilitation_coach ORDER BY habilitation;");
		System.out.print("Habilitations: ");
		String[] habilitationArray = Connexion.SCAN.nextLine().split(" ");
		System.out.print("Mot de passe: ");
		String password = Connexion.SCAN.nextLine();

		Login newEntry1 = new Login(idCoach, password, "Coach");
		Connexion.GESTION.insert(newEntry1, "Login");
		Coach newEntry2 = new Coach(idCoach, name, lastName);
		Connexion.GESTION.insert(newEntry2, "Coach");

		for(String habilitation : habilitationArray) {
			Connexion.GESTION.insert(new HabilitationCoach(idCoach, habilitation), "Habilitation_coach");
		}
		System.out.println("Coach ajouté dans la base de donnée");
	}

	static void checkCustomer() throws SQLException {
		System.out.println("Liste des Adhérants:");
		Connexion.GESTION.displayTable("Adherant");
	}

	static void checkCoach() throws SQLException {
		System.out.println("Liste des Coach:");
		Connexion.GESTION.displayTable("Coach");
	}

	static void createSession() throws SQLException {
		System.out.print("Type: ");
		String sessionType = Connexion.SCAN.nextLine();
		System.out.print("Date: ");
		String date = Connexion.SCAN.nextLine();
		System.out.print("Heure: ");
		int hour = Integer.parseInt(Connexion.SCAN.nextLine());
		System.out.print("Coach: ");
		String coach = Connexion.SCAN.nextLine();
		System.out.print("Salle: ");
		int location = Integer.parseInt(Connexion.SCAN.nextLine());
		System.out.print("Capacité: ");
		int capacity = Integer.parseInt(Connexion.SCAN.nextLine());
		System.out.print("Prix: ");
		int price = Integer.parseInt(Connexion.SCAN.nextLine());

		Cours newEntry = new Cours(0, sessionType, date, hour, coach, location, capacity, price);
		Connexion.GESTION.insert(newEntry, "Cours");
		System.out.println("Cours créé dans la base de donnée");
	}

	static void bookSession() throws SQLException {
		checkSession();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Connexion.SCAN.nextLine());
		checkSession();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Connexion.SCAN.nextLine());

		ReservationCours newEntry = new ReservationCours(idSession, idCustomer);
		Connexion.GESTION.insert(newEntry, "Reservation_cours");
		System.out.println("Enregistrement au cours effectué");
	}

	static void checkSession() throws SQLException {
		System.out.print("Date: ");
		String date = Connexion.SCAN.nextLine();

		String sql = "SELECT * FROM Cours WHERE date = " + Formating.format(date) + ";";
		Connexion.GESTION.permetDeFaireUnSelectSpecifique(sql);
	}

	static void cancelSession() throws SQLException {
		checkSession();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Connexion.SCAN.nextLine());
		
		String sql1 = "DELETE FROM Reservation_cours WHERE id_cours = " + Formating.format(idSession) + ";";
		Connexion.GESTION.execute(sql1);
		String sql2 = "DELETE FROM Cours WHERE id_cours = " + Formating.format(idSession) + ";";
		Connexion.GESTION.execute(sql2);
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
