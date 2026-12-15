package tablepackage;

import java.util.HashMap;
import data.Formating;
import data.IData;
import data.fieldType;

public class ReservationCours implements IData {

	private String values;
	private HashMap<String, fieldType> map;
	
	private int idCours;
	private int idAdherant;
	
	public ReservationCours(int idCours, int idAdherant) {
		this.idCours = idCours;
		this.idAdherant = idAdherant;
		getStruct();
	}

	@Override
	public void getStruct() {
		map = new HashMap<>();
		map.put("id_cours", fieldType.INT4);
		map.put("id_adherant", fieldType.INT4);
		values = Formating.format(idCours) + ","
				+ Formating.format(idAdherant);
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
		return "ReservationCours [idCours=" + idCours + ", idAdherant=" + idAdherant + "]";
	}

	public int getIdCours() {
		return idCours;
	}

	public void setIdCours(int idCours) {
		this.idCours = idCours;
	}

	public int getIdAdherant() {
		return idAdherant;
	}

	public void setIdAdherant(int idAdherant) {
		this.idAdherant = idAdherant;
	}

	
}
