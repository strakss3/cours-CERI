package tablepackage;

import java.util.HashMap;
import data.*;

public class Acces implements IData {

	private String values;
	private HashMap<String, fieldType> map;

	private String typeAcces;
	private int ficheAdherant;
	private int coordonneesBancaires;
	private	int loginsCoachsAcceuils;
	private	int historiqueCours;
	private int changementFormule;
	private int desinscriptionAdherant;
	private int coordonneesAdherantDesinscrit;
	private int formulesTarifs;
	private int planningCoursColl;
	private int reservationPerso;
	private int listeInscritsCours;
	private int fichesCoachs;
	private int habilitationsCoachs;
	private int disponibilitesCoachs;
	private int sallesEspaces;
	private int catalogueCrticles;
	private int stockArticles;
	private int historiqueAchatsPrêts;
	private int retoursArticles;
	private int factures;

	public Acces(String typeAcces, int ficheAdherant, int coordonneesBancaires, int loginsCoachsAcceuils,
			int historiqueCours, int changementFormule, int desinscriptionAdherant, int coordonneesAdherantDesinscrit,
			int formulesTarifs, int planningCoursColl, int reservationPerso, int listeInscritsCours, int fichesCoachs,
			int habilitationsCoachs, int disponibilitesCoachs, int sallesEspaces, int catalogueCrticles,
			int stockArticles, int historiqueAchatsPrêts, int retoursArticles, int factures) {
		this.typeAcces = typeAcces;
		this.ficheAdherant = ficheAdherant;
		this.coordonneesBancaires = coordonneesBancaires;
		this.loginsCoachsAcceuils = loginsCoachsAcceuils;
		this.historiqueCours = historiqueCours;
		this.changementFormule = changementFormule;
		this.desinscriptionAdherant = desinscriptionAdherant;
		this.coordonneesAdherantDesinscrit = coordonneesAdherantDesinscrit;
		this.formulesTarifs = formulesTarifs;
		this.planningCoursColl = planningCoursColl;
		this.reservationPerso = reservationPerso;
		this.listeInscritsCours = listeInscritsCours;
		this.fichesCoachs = fichesCoachs;
		this.habilitationsCoachs = habilitationsCoachs;
		this.disponibilitesCoachs = disponibilitesCoachs;
		this.sallesEspaces = sallesEspaces;
		this.catalogueCrticles = catalogueCrticles;
		this.stockArticles = stockArticles;
		this.historiqueAchatsPrêts = historiqueAchatsPrêts;
		this.retoursArticles = retoursArticles;
		this.factures = factures;
		getStruct();
	}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {
		return map.equals(tableStruct);
	}

	@Override
	public void getStruct() {
		this.map = new HashMap<>();
		map.put("type_acces", fieldType.VARCHAR);
		map.put("fiche_adherant", fieldType.INT4);
		map.put("coordonnees_bancaires", fieldType.INT4);
		map.put("logins_coachs_acceuils", fieldType.INT4);
		map.put("historique_cours", fieldType.INT4);
		map.put("changement_formule", fieldType.INT4);
		map.put("desinscription_adherant", fieldType.INT4);
		map.put("coordonnees_adherant_desinscrit", fieldType.INT4);
		map.put("formules_tarifs", fieldType.INT4);
		map.put("planning_cours_coll", fieldType.INT4);
		map.put("reservation_perso", fieldType.INT4);
		map.put("liste_inscrits_cours", fieldType.INT4);
		map.put("fiches_coachs", fieldType.INT4);
		map.put("habilitations_coachs", fieldType.INT4);
		map.put("disponibilites_coachs", fieldType.INT4);
		map.put("salles_espaces", fieldType.INT4);
		map.put("catalogue_articles", fieldType.INT4);
		map.put("stock_articles", fieldType.INT4);
		map.put("historique_achats_prets", fieldType.INT4);
		map.put("retours_articles", fieldType.INT4);
		map.put("factures", fieldType.INT4);
		this.values = Formating.format(typeAcces) + "," 
				+ Formating.format(ficheAdherant) + ","
				+ Formating.format(coordonneesBancaires) + ","
				+ Formating.format(loginsCoachsAcceuils) + ","
				+ Formating.format(historiqueCours) + ","
				+ Formating.format(changementFormule) + ","
				+ Formating.format(desinscriptionAdherant) + ","
				+ Formating.format(coordonneesAdherantDesinscrit) + ","
				+ Formating.format(formulesTarifs) + ","
				+ Formating.format(planningCoursColl) + ","
				+ Formating.format(reservationPerso) + ","
				+ Formating.format(listeInscritsCours) + ","
				+ Formating.format(fichesCoachs) + ","
				+ Formating.format(habilitationsCoachs) + ","
				+ Formating.format(disponibilitesCoachs) + ","
				+ Formating.format(sallesEspaces) + ","
				+ Formating.format(catalogueCrticles) + ","
				+ Formating.format(stockArticles) + ","
				+ Formating.format(historiqueAchatsPrêts) + ","
				+ Formating.format(retoursArticles) + ","
				+ Formating.format(factures);
	}

	@Override
	public String getValues() {
		return values;
	}

	@Override
	public HashMap<String, fieldType> getMap() {
		return map;
	}

	@Override
	public String toString() {
		return "Acces [typeAcces=" + typeAcces + ", ficheAdherant=" + ficheAdherant + ", coordonneesBancaires="
				+ coordonneesBancaires + ", loginsCoachsAcceuils=" + loginsCoachsAcceuils + ", historiqueCours="
				+ historiqueCours + ", changementFormule=" + changementFormule + ", desinscriptionAdherant="
				+ desinscriptionAdherant + ", coordonneesAdherantDesinscrit=" + coordonneesAdherantDesinscrit
				+ ", formulesTarifs=" + formulesTarifs + ", planningCoursColl=" + planningCoursColl
				+ ", reservationPerso=" + reservationPerso + ", listeInscritsCours=" + listeInscritsCours
				+ ", fichesCoachs=" + fichesCoachs + ", habilitationsCoachs=" + habilitationsCoachs
				+ ", disponibilitesCoachs=" + disponibilitesCoachs + ", sallesEspaces=" + sallesEspaces
				+ ", catalogueCrticles=" + catalogueCrticles + ", stockArticles=" + stockArticles
				+ ", historiqueAchatsPrêts=" + historiqueAchatsPrêts + ", retoursArticles=" + retoursArticles
				+ ", factures=" + factures + "]";
	}

	public String getTypeAcces() {
		return typeAcces;
	}

	public void setTypeAcces(String typeAcces) {
		this.typeAcces = typeAcces;
	}

	public int getFicheAdherant() {
		return ficheAdherant;
	}

	public void setFicheAdherant(int ficheAdherant) {
		this.ficheAdherant = ficheAdherant;
	}

	public int getCoordonneesBancaires() {
		return coordonneesBancaires;
	}

	public void setCoordonneesBancaires(int coordonneesBancaires) {
		this.coordonneesBancaires = coordonneesBancaires;
	}

	public int getloginsCoachsAcceuils() {
		return loginsCoachsAcceuils;
	}

	public void setloginsCoachsAcceuils(int loginsCoachsAcceuils) {
		this.loginsCoachsAcceuils = loginsCoachsAcceuils;
	}

	public int getHistoriqueCours() {
		return historiqueCours;
	}

	public void setHistoriqueCours(int historiqueCours) {
		this.historiqueCours = historiqueCours;
	}

	public int getChagementFormule() {
		return changementFormule;
	}

	public void setChagementFormule(int changementFormule) {
		this.changementFormule = changementFormule;
	}

	public int getDesincriptionAdgerant() {
		return desinscriptionAdherant;
	}

	public void setDesincriptionAdgerant(int desinscriptionAdherant) {
		this.desinscriptionAdherant = desinscriptionAdherant;
	}

	public int getCoordonneesAdgerantDesincrit() {
		return coordonneesAdherantDesinscrit;
	}

	public void setCoordonneesAdgerantDesincrit(int coordonneesAdherantDesinscrit) {
		this.coordonneesAdherantDesinscrit = coordonneesAdherantDesinscrit;
	}

	public int getFormulesTarifs() {
		return formulesTarifs;
	}

	public void setFormulesTarifs(int formulesTarifs) {
		this.formulesTarifs = formulesTarifs;
	}

	public int getPlanningCoursColl() {
		return planningCoursColl;
	}

	public void setPlanningCoursColl(int planningCoursColl) {
		this.planningCoursColl = planningCoursColl;
	}

	public int getReservationPerso() {
		return reservationPerso;
	}

	public void setReservationPerso(int reservationPerso) {
		this.reservationPerso = reservationPerso;
	}

	public int getListeInscritsCours() {
		return listeInscritsCours;
	}

	public void setListeInscritsCours(int listeInscritsCours) {
		this.listeInscritsCours = listeInscritsCours;
	}

	public int getFichesCoachs() {
		return fichesCoachs;
	}

	public void setFichesCoachs(int fichesCoachs) {
		this.fichesCoachs = fichesCoachs;
	}

	public int getHabilitationsCoachs() {
		return habilitationsCoachs;
	}

	public void setHabilitationsCoachs(int habilitationsCoachs) {
		this.habilitationsCoachs = habilitationsCoachs;
	}

	public int getDisponibilitesCoachs() {
		return disponibilitesCoachs;
	}

	public void setDisponibilitesCoachs(int disponibilitesCoachs) {
		this.disponibilitesCoachs = disponibilitesCoachs;
	}

	public int getSallesEspaces() {
		return sallesEspaces;
	}

	public void setSallesEspaces(int sallesEspaces) {
		this.sallesEspaces = sallesEspaces;
	}

	public int getCatalogueArticles() {
		return catalogueCrticles;
	}

	public void setCatalogueArticles(int catalogueCrticles) {
		this.catalogueCrticles = catalogueCrticles;
	}

	public int getStockArticles() {
		return stockArticles;
	}

	public void setStockArticles(int stockArticles) {
		this.stockArticles = stockArticles;
	}

	public int getHistoriqueAchats() {
		return historiqueAchatsPrêts;
	}

	public void setHistoriqueAchats(int historiqueAchatsPrêts) {
		this.historiqueAchatsPrêts = historiqueAchatsPrêts;
	}

	public int getRetoursArticles() {
		return retoursArticles;
	}

	public void setRetoursArticles(int retoursArticles) {
		this.retoursArticles = retoursArticles;
	}

	public int getFactures() {
		return factures;
	}

	public void setFactures(int factures) {
		this.factures = factures;
	}
}
