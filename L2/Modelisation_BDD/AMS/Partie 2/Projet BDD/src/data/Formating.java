package data;

public abstract class Formating {
	public static String format(Object o) {
		if(o == null) return "NULL";
		else return "'" + o + "'";
	}
}
