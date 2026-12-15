package tablepackage;

import java.util.HashMap;
import data.*;

public class HabilitationCoach implements IData {

	private String values;
	private HashMap<String, fieldType> map;
	
	private String idCoach;
	private String habilitation;
	
	public HabilitationCoach(String idCoach, String habilitation) {
		this.idCoach = idCoach;
		this.habilitation = habilitation;
		getStruct();
	}

	@Override
	public void getStruct() {
		this.map = new HashMap<>();
		map.put("id_coach", fieldType.VARCHAR);
		map.put("habilitation", fieldType.VARCHAR);
		this.values = Formating.format(idCoach) + "," 
				+ Formating.format(habilitation);
	}

	@Override
	public String getValues() {
		return values;
	}
	
	@Override
	public String toString() {
		return "HabilitationCoach [idCoach=" + idCoach + ", habilitation=" + habilitation + "]";
	}

	@Override
	public HashMap<String, fieldType> getMap() {
		return map;
	}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {
		return map.equals(tableStruct);
	}

	public String getIdCoach() {
		return idCoach;
	}

	public void setIdCoach(String idCoach) {
		this.idCoach = idCoach;
	}

	public String getHabilitation() {
		return habilitation;
	}

	public void setHabilitation(String habilitation) {
		this.habilitation = habilitation;
	}
}
