package tablepackage;

import java.time.LocalDate;
import java.util.HashMap;

import data.Formating;
import data.IData;
import data.fieldType;

public class HistoriqueLocation implements IData {

	private String values;
	private HashMap<String, fieldType> map;

	private int idHistLocat;
	private int idAdherant;
	private LocalDate dateLocation;
	private LocalDate dateRendu;

	public HistoriqueLocation(int idHistLocat, int idAdherant, LocalDate dateLocation, LocalDate dateRendu) {
		this.idHistLocat = idHistLocat;
		this.idAdherant = idAdherant;
		this.dateLocation = dateLocation;
		this.dateRendu = dateRendu;
		getStruct();
	}

	@Override
	public void getStruct() {
		map = new HashMap<>();
		map.put("id_hist_locat", fieldType.INT4);
		map.put("id_adherant", fieldType.INT4);
		map.put("date_location", fieldType.VARCHAR);
		map.put("date_rendu", fieldType.VARCHAR);
		values = "DEFAULT,"
				+ Formating.format(idAdherant) + ","
				+ Formating.format(dateLocation) + ","
				+ Formating.format(dateRendu);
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
		return "HistoriqueLocation [idHistLocat=" + idHistLocat + ", idAdherant=" + idAdherant + ", dateLocation="
				+ dateLocation + ", dateRendu=" + dateRendu + "]";
	}

	public int getIdHistLocat() {
		return idHistLocat;
	}

	public void setIdHistLocat(int idHistLocat) {
		this.idHistLocat = idHistLocat;
	}

	public int getIdAdherant() {
		return idAdherant;
	}

	public void setIdAdherant(int idAdherant) {
		this.idAdherant = idAdherant;
	}

	public LocalDate getDateLocation() {
		return dateLocation;
	}

	public void setDateLocation(LocalDate dateLocation) {
		this.dateLocation = dateLocation;
	}

	public LocalDate getDateRendu() {
		return dateRendu;
	}

	public void setDateRendu(LocalDate dateRendu) {
		this.dateRendu = dateRendu;
	}
}
