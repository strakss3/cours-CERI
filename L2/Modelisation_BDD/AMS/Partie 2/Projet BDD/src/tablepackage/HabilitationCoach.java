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
		this.map = new HashMap<>();
		this.values = Formating.format(idCoach) + "," + Formating.format(habilitation);
		getStruct();
	}

	@Override
	public void getStruct() {
		map.put("id_coach", fieldType.VARCHAR);
		map.put("habilitation", fieldType.VARCHAR);
		values = getValues();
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
