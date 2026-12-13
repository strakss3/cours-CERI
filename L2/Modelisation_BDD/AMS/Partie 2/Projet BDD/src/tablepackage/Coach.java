package tablepackage;

import java.util.HashMap;

import data.IData;
import data.fieldType;

public class Coach implements IData {

	private String values;
	private HashMap<String, fieldType> map;
	
	private int idCoach;
	private String nom;
	private String prenom;
		
	public Coach(int idCoach, String nom, String prenom) {
		this.idCoach = idCoach;
		this.nom = nom;
		this.prenom = prenom;
		this.map = new HashMap<>();
		getStruct();
	}

	@Override
	public void getStruct() {
		map.put("id_coach", fieldType.INT4);
		map.put("nom", fieldType.VARCHAR);
		map.put("prenom", fieldType.VARCHAR);
		values = getValues();
	}

	@Override
	public String getValues() {
		return "DEFAULT," + format(nom) + "," + format(prenom);
	}

	private static String format(Object o) {
		if(o == null) return "NULL";
		else return "'" + o + "'";
	}

	@Override
	public HashMap<String, fieldType> getMap() {
		return map;
	}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {
		if(map.isEmpty()) {
			getStruct();
		}
		return map.equals(tableStruct);
	}

	@Override
	public String toString() {
		return "Coach [idCoach=" + idCoach + ", nom=" + nom + ", prenom=" + prenom + "]";
	}

	public int getIdCoach() {
		return idCoach;
	}

	public void setIdCoach(int idCoach) {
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
