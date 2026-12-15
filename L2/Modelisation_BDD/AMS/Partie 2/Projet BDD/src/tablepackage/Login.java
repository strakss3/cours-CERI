package tablepackage;

import java.util.HashMap;
import data.*;

public class Login implements IData {

	private String values;
	private HashMap<String, fieldType> map;

	private String identifiant;
	private String password;
	private String typeAcces;

	public Login(String identifiant, String password, String typeAcces) {
		this.identifiant = identifiant;
		this.password = password;
		this.typeAcces = typeAcces;
		this.getStruct();
	}

	@Override
	public void getStruct() {
		this.map = new HashMap<>();
		map.put("identifiant", fieldType.VARCHAR);
		map.put("password", fieldType.VARCHAR);
		map.put("type_acces", fieldType.VARCHAR);
		this.values = "DEFAULT,"
				+ Formating.format(identifiant) + ","
				+ Formating.format(password) + ","
				+ Formating.format(typeAcces);
	}

	@Override
	public HashMap<String, fieldType> getMap() {return map;}

	@Override
	public String getValues() {return values;}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {return map.equals(tableStruct);}

	@Override
	public String toString() {
		return "Login [identifiant=" + identifiant + ", password=" + password + ", typeAcces=" + typeAcces + "]";
	}

	public String getidentifiant() {
		return identifiant;
	}

	public String getpassword() {
		return password;
	}

	public String gettype_acces() {
		return typeAcces;
	}

	public void setidentifiant(String e) {
		this.identifiant = e;
	}

	public void setpassword(String e) {
		this.password = e;
	}

	public void settype_acces(String e) {
		this.typeAcces = e;
	}

}