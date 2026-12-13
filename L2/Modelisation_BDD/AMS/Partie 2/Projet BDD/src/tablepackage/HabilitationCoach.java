package tablepackage;

import java.util.HashMap;

import data.IData;
import data.fieldType;

public class HabilitationCoach implements IData {

	private String values;
	private HashMap<String, fieldType> map;
	
	private int idCoach;
	private String habilitation;
	
	
	
	public HabilitationCoach(int idCoach, String habilitation) {
		this.idCoach = idCoach;
		this.habilitation = habilitation;
		this.map = new HashMap<>();
		getStruct();
	}

	@Override
	public void getStruct() {
		map.put("id_coach", fieldType.INT4);
		map.put("habilitation", fieldType.VARCHAR);
		values = getValues();
	}

	@Override
	public String getValues() {
		return format(idCoach) + "," + format(habilitation);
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
		if (map.isEmpty()) {
			getStruct();
		}
		return map.equals(tableStruct);
	}

	public int getIdCoach() {
		return idCoach;
	}

	public void setIdCoach(int idCoach) {
		this.idCoach = idCoach;
	}

	public String getHabilitation() {
		return habilitation;
	}

	public void setHabilitation(String habilitation) {
		this.habilitation = habilitation;
	}
}
