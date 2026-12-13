package tablepackage;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;

import data.*;

public class Adherant implements IData {

	private String values;
	private HashMap<String, fieldType> map;

	private int idAdherant;
	private String nom;
	private String prenom;
	private String adresse;
	private String email;
	private String rib;
	private int idFormule;
	private LocalDate dateInscription;
	private LocalDate dateDesinscription;
	private LocalDate dateModifFormule;

	public Adherant(int idAdherant, String nom, String prenom, String adresse, String email, String rib, int idFormule, LocalDate dateInscription, LocalDate dateDesinscription, LocalDate dateModifFormule) {
		this.idAdherant = idAdherant;
		this.nom = nom;
		this.prenom = prenom;
		this.adresse = adresse;
		this.email = email;
		this.rib = rib;
		this.idFormule = idFormule;
		this.dateInscription = dateInscription;
		this.dateDesinscription = dateDesinscription;
		this.dateModifFormule = dateModifFormule;
		this.map = new HashMap<>();
		getStruct();
	}

	@Override
	public void getStruct() {
		map.put("id_adherant", fieldType.INT4);
		map.put("nom", fieldType.VARCHAR);
		map.put("prenom", fieldType.VARCHAR);
		map.put("adresse", fieldType.VARCHAR);
		map.put("email", fieldType.VARCHAR);
		map.put("rib", fieldType.VARCHAR);
		map.put("id_formule", fieldType.INT4);
		map.put("date_insciptn", fieldType.DATE);
		map.put("date_desinscription", fieldType.DATE);
		map.put("date_modif_formule", fieldType.DATE);
		values = getValues();
	}

	@Override
	public HashMap<String, fieldType> getMap() {
		return map;
	}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {
		if (map.isEmpty()) {
			getStruct();
		}
		return map.equals(tableStruct);
	}

	@Override
	public String getValues() {
		return "DEFAULT," + str(nom) + "," + str(prenom) + "," + str(adresse) + "," + str(email) + ","
				+ str(rib) + "," + idFormule + "," + date(dateInscription) + "," + date(dateDesinscription) + ","
				+ date(dateModifFormule);
	}

	private static String str(String s) {
		return s == null ? "NULL" : "'" + s.replace("'", "''") + "'";
	}

	private static String date(LocalDate d) {
		return d == null ? "NULL" : "'" + d + "'";
	}

	@Override
	public String toString() {
		return "Adherant [id=" + idAdherant + ", nom=" + nom + ", prenom=" + prenom + ", adresse=" + adresse
				+ ", email=" + email + ", rib=" + rib + ", idFormule=" + idFormule + ", inscription="
				+ dateInscription + ", desinscription=" + dateDesinscription + ", modifFormule="
				+ dateModifFormule + "]";
	}

	public int getIdAdherant() { return idAdherant; }
	public void setIdAdherant(int idAdherant) { this.idAdherant = idAdherant; }

	public String getNom() { return nom; }
	public void setNom(String nom) { this.nom = nom; }

	public String getPrenom() { return prenom; }
	public void setPrenom(String prenom) { this.prenom = prenom; }

	public String getAdresse() { return adresse; }
	public void setAdresse(String adresse) { this.adresse = adresse; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getRib() { return rib; }
	public void setRib(String rib) { this.rib = rib; }

	public int getIdFormule() { return idFormule; }
	public void setIdFormule(int idFormule) { this.idFormule = idFormule; }

	public LocalDate getDateInscription() { return dateInscription; }
	public void setDateInscription(LocalDate dateInscription) { this.dateInscription = dateInscription; }

	public LocalDate getDateDesinscription() { return dateDesinscription; }
	public void setDateDesinscription(LocalDate dateDesinscription) { this.dateDesinscription = dateDesinscription; }

	public LocalDate getDateModifFormule() { return dateModifFormule; }
	public void setDateModifFormule(LocalDate dateModifFormule) { this.dateModifFormule = dateModifFormule; }
}