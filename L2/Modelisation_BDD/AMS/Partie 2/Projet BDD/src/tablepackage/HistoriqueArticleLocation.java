package tablepackage;

import java.util.HashMap;
import data.*;

public class HistoriqueArticleLocation implements IData {
    
	private String values;
    private HashMap<String, fieldType> map;
    
    private int idHistLocat;
    private int idArticleLocat;

    public HistoriqueArticleLocation(int idHistLocat, int idArticleLocat) {
        this.idHistLocat = idHistLocat;
        this.idArticleLocat = idArticleLocat;
        this.getStruct();
    }

    @Override
    public void getStruct() {
    	map = new HashMap<>();
        map.put("id_hist_locat", fieldType.INT4);
        map.put("id_article_locat", fieldType.INT4);
        values = Formating.format(idHistLocat) + ","
        		+ Formating.format(idArticleLocat); 
    }

    @Override
    public HashMap<String, fieldType> getMap() {return map;}

    @Override
    public String getValues() {return values;}

    @Override
    public boolean check(HashMap<String, fieldType> tableStruct) {return map.equals(tableStruct);}

    @Override
    public String toString() {
        return "HistoriqueArticleLocation ["
        + "idHistLocat=" + idHistLocat
        + "idArticleLocat=" + idArticleLocat
        + "]";
    }

    public int getidHistLocat() {
        return idHistLocat;
    }

    public int getidArticleLocat() {
        return idArticleLocat;
    }

    public void setidHistLocat(int e) {
        this.idHistLocat = e;
    }

    public void setidArticleLocat(int e) {
        this.idArticleLocat = e;
    }

}