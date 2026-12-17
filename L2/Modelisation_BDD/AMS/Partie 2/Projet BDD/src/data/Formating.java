package data;

/** classe qui permet de formatter correctement les attributs et les valeurs null
 * 
 */
public abstract class Formating {
	/** permet de formatter correctement les attributs et les valeurs null
	 * @param o objet a formatter
	 * @return
	 */
	public static String format(Object o) {
		if(o == null) return "NULL";
		else return "'" + o + "'";
	}
}
