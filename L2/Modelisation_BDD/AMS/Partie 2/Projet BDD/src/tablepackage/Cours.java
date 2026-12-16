package tablepackage;

import java.util.HashMap;
import data.*;
import java.time.LocalDate;

public class Cours implements IData {
    
	private String values;
    private HashMap<String, fieldType> map;
    
    private int idCours;
    private String typeCours;
    private LocalDate date;
    private int creneau;
    private String idCoach;
    private int idSalle;
    private int capacite;
    private int prix;

    public Cours(int idCours, String typeCours, LocalDate date, int creneau, String idCoach, int idSalle, int capacite, int prix) {
        this.idCours = idCours;
        this.typeCours = typeCours;
        this.date = date;
        this.creneau = creneau;
        this.idCoach = idCoach;
        this.idSalle = idSalle;
        this.capacite = capacite;
        this.prix = prix;
        this.getStruct();
    }

    @Override
    public void getStruct() {
    	this.map = new HashMap<>();
        map.put("id_cours", fieldType.INT4);
        map.put("type_cours", fieldType.VARCHAR);
        map.put("date", fieldType.DATE);
        map.put("creneau", fieldType.INT4);
        map.put("id_coach", fieldType.VARCHAR);
        map.put("id_salle", fieldType.INT4);
        map.put("capacite", fieldType.INT4);
        map.put("prix", fieldType.NUMERIC);
        this.values = "DEFAULT,"
        		+ Formating.format(typeCours) + ","
        		+ Formating.format(date) + ","
        		+ Formating.format(creneau) + ","
        		+ Formating.format(idCoach) + ","
        		+ Formating.format(idSalle) + ","
        		+ Formating.format(capacite) + ","
        		+ Formating.format(prix);
    }

    @Override
    public HashMap<String, fieldType> getMap() {return map;}

    @Override
    public String getValues() {return values;}

    @Override
    public boolean check(HashMap<String, fieldType> tableStruct) {return map.equals(tableStruct);}

    @Override
    public String toString() {
        return "Cours ["
        + "idCours=" + idCours
        + "typeCours=" + typeCours
        + "date=" + date
        + "creneau=" + creneau
        + "idCoach=" + idCoach
        + "idSalle=" + idSalle
        + "capacite=" + capacite
        + "prix=" + prix
        + "]";
    }

    public int getidCours() {
        return idCours;
    }

    public String gettypeCours() {
        return typeCours;
    }

    public LocalDate getdate() {
        return date;
    }

    public int getcreneau() {
        return creneau;
    }

    public String getidCoach() {
        return idCoach;
    }

    public int getidSalle() {
        return idSalle;
    }

    public int getcapacite() {
        return capacite;
    }

    public int getprix() {
        return prix;
    }

    public void setidCours(int e) {
        this.idCours = e;
    }

    public void settypeCours(String e) {
        this.typeCours = e;
    }

    public void setdate(LocalDate e) {
        this.date = e;
    }

    public void setcreneau(int e) {
        this.creneau = e;
    }

    public void setidCoach(String e) {
        this.idCoach = e;
    }

    public void setidSalle(int e) {
        this.idSalle = e;
    }

    public void setcapacite(int e) {
        this.capacite = e;
    }

    public void setprix(int e) {
        this.prix = e;
    }

}