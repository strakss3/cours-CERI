package data;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import tablepackage.*;

@FunctionalInterface
interface CommandCreator {
	void run() throws SQLException;
}

public class Command {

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
		System.out.println("Commandes disponibles...");
		System.out.println("HELP");
		System.out.println("CREATE CUSTOMER");
		System.out.println("CREATE COACH");
		System.out.println("CREATE SESSION");
		System.out.println("CHECK CUSTOMER");
		System.out.println("CHECK COACH");
		System.out.println("CHECK SESSION");
		System.out.println("BOOK SESSION");
		System.out.println("CANCEL SESSION");
		System.out.println("LOAN");
		System.out.println("RETURN");
		System.out.println("QUIT");
		System.out.println();
	}

	static void createCustomer() throws SQLException, NumberFormatException {
		System.out.print("Nom: ");
		String name = Main.SCAN.nextLine();
		System.out.print("Prenom: ");
		String lastName = Main.SCAN.nextLine();
		System.out.print("Adresse: ");
		String address = Main.SCAN.nextLine();
		System.out.print("Email: ");
		String email = Main.SCAN.nextLine();
		System.out.print("RIB: ");
		String rib = Main.SCAN.nextLine();
		System.out.println("Liste des formules:");
		Main.GESTION.displayTable("Formule");
		System.out.print("Formule: ");
		int formule = Integer.parseInt(Main.SCAN.nextLine());
		System.out.print("Mot de passe: ");
		String password = Main.SCAN.nextLine();

		Login newEntry1 = new Login(email, password, "Adherant");
		Main.GESTION.insert(newEntry1, "Login");
		Adherant newEntry2 = new Adherant(0, name, lastName, address, email, rib, formule, LocalDate.now(), null, null);
		Main.GESTION.insert(newEntry2, "Adherant");
		System.out.println("Adherant ajouté dans la base de donnée");
	}

	static void createCoach() throws SQLException {
		System.out.print("Nom: ");
		String name = Main.SCAN.nextLine();
		System.out.print("Prenom: ");
		String lastName = Main.SCAN.nextLine();
		String idCoach = name + "." + lastName;
		System.out.println("Liste des habilitations déjà existantes:");
		Main.GESTION.execute("SELECT DISTINCT habilitaion FROM Habilitation_coach ORDER BY habilitation;");
		System.out.print("Habilitations: ");
		String[] habilitationArray = Main.SCAN.nextLine().split(" ");
		System.out.print("Mot de passe: ");
		String password = Main.SCAN.nextLine();

		Login newEntry1 = new Login(idCoach, password, "Coach");
		Main.GESTION.insert(newEntry1, "Login");
		Coach newEntry2 = new Coach(idCoach, name, lastName);
		Main.GESTION.insert(newEntry2, "Coach");

		for(String habilitation : habilitationArray) {
			Main.GESTION.insert(new HabilitationCoach(idCoach, habilitation), "Habilitation_coach");
		}
		System.out.println("Coach ajouté dans la base de donnée");
	}

	static void checkCustomer() throws SQLException {
		System.out.println("Liste des Adhérants:");
		Main.GESTION.displayTable("Adherant");
	}

	static void checkCoach() throws SQLException {
		System.out.println("Liste des Coach:");
		Main.GESTION.displayTable("Coach");
	}

	static void createSession() throws SQLException, DateTimeParseException {
		System.out.print("Type: ");
		String sessionType = Main.SCAN.nextLine();
		System.out.print("Date: ");
		LocalDate date = LocalDate.parse(Main.SCAN.nextLine());
		System.out.print("Heure: ");
		int hour = Integer.parseInt(Main.SCAN.nextLine());
		System.out.print("Coach: ");
		String coach = Main.SCAN.nextLine();
		System.out.print("Salle: ");
		int location = Integer.parseInt(Main.SCAN.nextLine());
		System.out.print("Capacité: ");
		int capacity = Integer.parseInt(Main.SCAN.nextLine());
		System.out.print("Prix: ");
		int price = Integer.parseInt(Main.SCAN.nextLine());

		Cours newEntry = new Cours(0, sessionType, date, hour, coach, location, capacity, price);
		Main.GESTION.insert(newEntry, "Cours");
		System.out.println("Cours créé dans la base de donnée");
	}

	static void bookSession() throws SQLException {
		checkSession();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Main.SCAN.nextLine());
		checkCustomer();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());

		ReservationCours newEntry = new ReservationCours(idSession, idCustomer);
		Main.GESTION.insert(newEntry, "Reservation_cours");
		System.out.println("Enregistrement au cours effectué");
	}

	static void checkSession() throws SQLException {
		System.out.print("Date: ");
		String date = Main.SCAN.nextLine();

		String sql = "SELECT * FROM Cours WHERE date = " + Formating.format(date) + ";";
		Main.GESTION.permetDeFaireUnSelectSpecifique(sql);
	}

	static void cancelSession() throws SQLException {
		checkSession();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Main.SCAN.nextLine());
		
		String sql1 = "DELETE FROM Reservation_cours WHERE id_cours = " + Formating.format(idSession) + ";";
		Main.GESTION.execute(sql1);
		String sql2 = "DELETE FROM Cours WHERE id_cours = " + Formating.format(idSession) + ";";
		Main.GESTION.execute(sql2);
	}

	static void loanArticle() throws SQLException {
		System.out.println("Articles disponible:");
		String sql = "SELECT * "
				+ "FROM Article_location a "
				+ "WHERE NOT EXISTS ("
				+ "SELECT * "
				+ "FROM Historique_article_location hal"
				+ "NATURAL JOIN Historique_location hl"
				+ "WHERE hal.id_article_locat = a.id_article_locat"
				+ "AND hl.date_rendu IS NULL);";
		Main.GESTION.permetDeFaireUnSelectSpecifique(sql);
		System.out.println("Id de l'article:");
		int idArticle = Integer.parseInt(Main.SCAN.nextLine());
		checkCustomer();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());
		
		sql = "SELECT MAX(id_hist_locat) "
				+ "FROM Historique_location "
				+ "WHERE date_location = "
				+ Formating.format(LocalDate.now())
				+ "AND date_rendu IS NULL;";
		HistoriqueLocation newEntry1 = new HistoriqueLocation(0, idCustomer, LocalDate.now(), null);
		Main.GESTION.insert(newEntry1, "Historique_location");
		int idHistLocat = Integer.parseInt(Main.GESTION.permetDavoirLeResultatViaUnSelect(sql));
		HistoriqueArticleLocation newEntry2 = new HistoriqueArticleLocation(idHistLocat, idArticle);
		Main.GESTION.insert(newEntry2, "Historique_article_location");
		System.out.println("Article loué");
	}

	static void returnArticle() throws SQLException {
		checkCustomer();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());
		String sql = "SELECT a.*"
				+ "FROM Article_location a"
				+ "JOIN Historique_article_location hal"
				+ "    ON a.id_article_locat = hal.id_article_locat"
				+ "JOIN Historique_location hl"
				+ "    ON hal.id_hist_locat = hl.id_hist_locat"
				+ "WHERE hl.date_rendu IS NULL"
				+ "AND hl.id_adherant = "
				+ Formating.format(idCustomer) + ";";	
		System.out.println("Articles loué de l'adhérant:");
		Main.GESTION.permetDeFaireUnSelectSpecifique(sql);
		System.out.print("Id de l'article:");
		int idArticle= Integer.parseInt(Main.SCAN.nextLine());
		
		sql = "UPDATE Historique_location hl"
				+ " SET date_rendu = "
				+ Formating.format(LocalDate.now())
				+ " WHERE hl.id_adherant = "
				+ Formating.format(idCustomer)
				+ " AND hl.date_rendu IS NULL"
				+ "AND EXISTS ("
				+ "    SELECT 1"
				+ "    FROM Historique_article_location hal"
				+ "    WHERE hal.id_hist_locat = hl.id_hist_locat"
				+ "    AND hal.id_article_locat = "
				+ Formating.format(idArticle)
				+ ");";
		Main.GESTION.execute(sql);
		System.out.println("Article rendu");
	}

	static void quit() {
		System.out.println("Closing program...");
		Main.RUNNING = false;
	}
}
