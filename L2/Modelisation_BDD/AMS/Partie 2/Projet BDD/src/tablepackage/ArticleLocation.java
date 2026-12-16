package tablepackage;

import java.util.HashMap;
import data.*;

public class ArticleLocation implements IData {

	private String values;
	private HashMap<String, fieldType> map;

	private int idArticleLocat;
	private String nom;
	private int prix;
	private String etat;

	public ArticleLocation(int idArticleLocat, String nom, int prix, String etat) {
		this.idArticleLocat = idArticleLocat;
		this.nom = nom;
		this.prix = prix;
		this.etat = etat;
		getStruct();
	}

	@Override
	public void getStruct() {
		map = new HashMap<>();
		map.put("id_article_locat", fieldType.INT4);
		map.put("nom", fieldType.VARCHAR);
		map.put("prix", fieldType.NUMERIC);
		map.put("etat", fieldType.VARCHAR);
		values = "DEFAULT,"
				+ Formating.format(nom) + ","
				+ Formating.format(prix) + ","
				+ Formating.format(etat);
	}

	@Override
	public HashMap<String, fieldType> getMap() {return map;}

	@Override
	public String getValues() {return values;}

	@Override
	public boolean check(HashMap<String, fieldType> tableStruct) {return map.equals(tableStruct);}

	@Override
	public String toString() {
		return "ArticleLocation [idArticleLocat=" + idArticleLocat + ", nom=" + nom + ", prix=" + prix + ", etat="
				+ etat + "]";
	}

	public int getIdArticleLocat() {
		return idArticleLocat;
	}

	public void setIdArticleLocat(int idArticleLocat) {
		this.idArticleLocat = idArticleLocat;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getPrix() {
		return prix;
	}

	public void setPrix(int prix) {
		this.prix = prix;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}
}