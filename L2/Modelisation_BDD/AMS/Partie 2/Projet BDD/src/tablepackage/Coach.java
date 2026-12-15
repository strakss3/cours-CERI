package tablepackage;

import java.util.HashMap;
import data.*;

public class Coach implements IData {

	private String values;
	private HashMap<String, fieldType> map;
	
	private String idCoach;
	private String nom;
	private String prenom;
		
	public Coach(String idCoach, String nom, String prenom) {
		this.idCoach = idCoach;
		this.nom = nom;
		this.prenom = prenom;
		getStruct();
	}

	@Override
	public void getStruct() {
		this.map = new HashMap<>();
		map.put("id_coach", fieldType.VARCHAR);
		map.put("nom", fieldType.VARCHAR);
		map.put("prenom", fieldType.VARCHAR);
		this.values = Formating.format(idCoach) + "," 
				+ Formating.format(nom) + ","
				+ Formating.format(prenom);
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
	public boolean check(HashMap<String, fieldType> tableStruct) {
		return map.equals(tableStruct);
	}

	@Override
	public String toString() {
		return "Coach [idCoach=" + idCoach + ", nom=" + nom + ", prenom=" + prenom + "]";
	}

	public String getIdCoach() {
		return idCoach;
	}

	public void setIdCoach(String idCoach) {
		this.idCoach = idCoach;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	
	

}
