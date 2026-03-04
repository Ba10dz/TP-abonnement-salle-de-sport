public class Prestation {
    private String code;
    private String libelle;
    private double prix;

    public Prestation(String code, String libelle, double prix) {
        this.code = code;
        this.libelle = libelle;
        this.prix = prix;
    }

    public String getCode() {
        return code;
    }

    public double getPrix() {
        return prix;
    }

    public String toString() {
        return libelle + " (" + prix + "€)";
    }
}