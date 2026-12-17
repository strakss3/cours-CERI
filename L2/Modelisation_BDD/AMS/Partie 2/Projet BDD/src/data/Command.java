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
		MAP_COMMAND.put("DISPLAY TABLE", Command::displayTable);
		MAP_COMMAND.put("STRUCT", Command::struct);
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
		System.out.println("DISPLAY TABLE");
		System.out.println("STRUCT");
		System.out.println("CREATE CUSTOMER");
		System.out.println("CREATE COACH");
		System.out.println("CREATE SESSION");
		System.out.println("CHECK CUSTOMER");
		System.out.println("CHECK COACH");
		System.out.println("CHECK SESSION");
		System.out.println("BOOK SESSION");
		System.out.println("CANCEL SESSION");
		System.out.println("LOAN ARTICLE");
		System.out.println("RETURN ARTICLE");
		System.out.println("QUIT");
		System.out.println();
	}
	
	static void displayTable() throws SQLException {
		System.out.println("Nom de la table:");
		String tableName = Main.SCAN.nextLine();
		System.out.println();
		Main.GESTION.displayTable(tableName);
		System.out.println();
	}
	
	static void struct() throws SQLException {
		System.out.println("Nom de la table:");
		String tableName = Main.SCAN.nextLine();
		System.out.println();
		Main.GESTION.structTable(tableName, true);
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
		System.out.println();
		System.out.println("Liste des formules:");
		Main.GESTION.displayTable("Formule");
		System.out.println();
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
		System.out.println();
		System.out.println("Liste des habilitations déjà existantes:");
		Main.GESTION.customSelectQuery("SELECT DISTINCT habilitation FROM Habilitation_coach ORDER BY habilitation;");
		System.out.println();
		System.out.print("Habilitations (séparées par des virgules): ");
		String[] habilitationArray = Main.SCAN.nextLine().split(",");
		System.out.print("Mot de passe: ");
		String password = Main.SCAN.nextLine();

		Login newEntry1 = new Login(idCoach, password, "Coach");
		Main.GESTION.insert(newEntry1, "Login");
		Coach newEntry2 = new Coach(idCoach, name, lastName);
		Main.GESTION.insert(newEntry2, "Coach");

		for(String habilitation : habilitationArray) {
			Main.GESTION.insert(new HabilitationCoach(idCoach, habilitation.trim()), "Habilitation_coach");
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
		System.out.println();
		checkSession();
		System.out.println();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Main.SCAN.nextLine());
		System.out.println();
		checkCustomer();
		System.out.println();
		System.out.print("Id de l'adhérant: ");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());

		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Cours WHERE id_cours = " + idSession + ";") == 0) {
			throw new IllegalStateException("Ce cours n'existe pas.");
		}
		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Adherant WHERE id_adherant = " + idCustomer + ";") == 0) {
			throw new IllegalStateException("Cet adhérent n'existe pas.");
		}
		int remainingPlaces = Main.GESTION.selectInt("SELECT capacite - (SELECT COUNT(*) FROM Reservation_cours WHERE id_cours = " + idSession + ") "
				+ "FROM Cours WHERE id_cours = " + idSession + ";");
		if (remainingPlaces <= 0) {
			throw new IllegalStateException("Réservation refusée : ce cours est complet.");
		}
		int sameHour = Main.GESTION.selectInt("SELECT COUNT(*) "
				+ "FROM Reservation_cours r "
				+ "JOIN Cours c ON c.id_cours = r.id_cours "
				+ "JOIN Cours t ON t.id_cours = " + idSession + " "
				+ "WHERE r.id_adherant = " + idCustomer + " "
				+ "AND c.date = t.date AND c.creneau = t.creneau;");
		if (sameHour > 0) {
			throw new IllegalStateException("Réservation refusée : l'adhérent a déjà une réservation sur ce créneau (RG29).");
		}

		ReservationCours newEntry = new ReservationCours(idSession, idCustomer);
		Main.GESTION.insert(newEntry, "Reservation_cours");
		System.out.println("Enregistrement au cours effectué");
	}

	static void checkSession() throws SQLException {
		System.out.print("Date: ");
		String date = Main.SCAN.nextLine();
		System.out.println();
		String sql = "SELECT * FROM Cours WHERE date = " + Formating.format(date) + ";";
		Main.GESTION.customSelectQuery(sql);
	}

	static void cancelSession() throws SQLException {
		System.out.println();
		checkSession();
		System.out.println();
		System.out.print("Id du cours: ");
		int idSession = Integer.parseInt(Main.SCAN.nextLine());
		System.out.println();
		checkCustomer();
		System.out.println();
		System.out.print("Id de l'adhérant: ");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());

		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Reservation_cours WHERE id_cours = " + idSession
				+ " AND id_adherant = " + idCustomer + ";") == 0) {

			throw new IllegalStateException("Aucune réservation de cet adhérent pour ce cours.");
		}
		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Cours WHERE id_cours = " 
				+ idSession +  " AND (date + creneau * INTERVAL '1 hour') >= NOW() AND (date + creneau * INTERVAL '1 hour') < NOW() + INTERVAL '2 hours';") > 0) {
			throw new IllegalStateException("Annulation impossible : le cours commence dans moins de 2 heures ou est passé, il est décompté.");
		}

		Main.GESTION.execute("DELETE FROM Reservation_cours WHERE id_cours = " + idSession + " AND id_adherant = " + idCustomer + ";");
		System.out.println("Réservation annulée");
	}

	static void loanArticle() throws SQLException {
		System.out.println("Articles disponible:");
		String sql = "SELECT * "
				+ "FROM Article_location a "
				+ "WHERE NOT EXISTS ("
				+ "SELECT * "
				+ "FROM Historique_article_location hal "
				+ "NATURAL JOIN Historique_location hl "
				+ "WHERE hal.id_article_locat = a.id_article_locat "
				+ "AND hl.date_rendu IS NULL);";
		Main.GESTION.customSelectQuery(sql);
		System.out.println("Id de l'article:");
		int idArticle = Integer.parseInt(Main.SCAN.nextLine());
		System.out.println();
		checkCustomer();
		System.out.println();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());

		// L'article doit exister et ne pas être déjà prêté
		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Article_location WHERE id_article_locat = " + idArticle + ";") == 0) {
			throw new IllegalStateException("Cet article n'existe pas.");
		}
		if (Main.GESTION.selectInt("SELECT COUNT(*) "
				+ "FROM Historique_article_location hal "
				+ "JOIN Historique_location hl ON hl.id_hist_locat = hal.id_hist_locat "
				+ "WHERE hal.id_article_locat = " + idArticle + " "
				+ "AND hl.date_rendu IS NULL;") > 0) {
			throw new IllegalStateException("Cet article est déjà prêté, il n'a pas encore été rendu.");
		}
		if (Main.GESTION.selectInt("SELECT COUNT(*) FROM Adherant WHERE id_adherant = " + idCustomer + ";") == 0) {
			throw new IllegalStateException("Cet adhérent n'existe pas.");
		}

		HistoriqueLocation newEntry1 = new HistoriqueLocation(0, idCustomer, LocalDate.now(), null);
		Main.GESTION.insert(newEntry1, "Historique_location");
		sql = "SELECT MAX(id_hist_locat) "
				+ "FROM Historique_location "
				+ "WHERE id_adherant = " + idCustomer + " "
				+ "AND date_location = " + Formating.format(LocalDate.now()) + " "
				+ "AND date_rendu IS NULL;";
		int idHistLocat = Integer.parseInt(Main.GESTION.selectQueryFirstResult(sql));
		HistoriqueArticleLocation newEntry2 = new HistoriqueArticleLocation(idHistLocat, idArticle);
		Main.GESTION.insert(newEntry2, "Historique_article_location");
		System.out.println("Article loué");
	}

	static void returnArticle() throws SQLException {
		System.out.println();
		checkCustomer();
		System.out.println();
		System.out.print("Id de l'adhérant:");
		int idCustomer = Integer.parseInt(Main.SCAN.nextLine());
		String sql = "SELECT a.* "
				+ "FROM Article_location a "
				+ "JOIN Historique_article_location hal "
				+ "    ON a.id_article_locat = hal.id_article_locat "
				+ "JOIN Historique_location hl "
				+ "    ON hal.id_hist_locat = hl.id_hist_locat "
				+ "WHERE hl.date_rendu IS NULL "
				+ "AND hl.id_adherant = "
				+ Formating.format(idCustomer) + ";";
		System.out.println("Articles loué de l'adhérant:");
		Main.GESTION.customSelectQuery(sql);
		System.out.println();
		System.out.print("Id de l'article:");
		int idArticle = Integer.parseInt(Main.SCAN.nextLine());

		if (Main.GESTION.selectInt("SELECT COUNT(*) "
				+ "FROM Historique_location hl "
				+ "JOIN Historique_article_location hal ON hal.id_hist_locat = hl.id_hist_locat "
				+ "WHERE hl.id_adherant = " + idCustomer + " "
				+ "AND hl.date_rendu IS NULL "
				+ "AND hal.id_article_locat = " + idArticle + ";") == 0) {
			throw new IllegalStateException("Aucun prêt en cours de cet article pour cet adhérent.");
		}

		sql = "UPDATE Historique_location hl"
				+ " SET date_rendu = "
				+ Formating.format(LocalDate.now())
				+ " WHERE hl.id_adherant = "
				+ Formating.format(idCustomer)
				+ " AND hl.date_rendu IS NULL"
				+ " AND EXISTS ("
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
