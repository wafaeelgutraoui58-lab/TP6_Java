package ma.tp.collections;

public class Livre {
    private String isbn;
    private String titre;
    private String auteur;
    private int annee;

    public Livre(String isbn, String titre, String auteur, int annee) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }

    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnnee() { return annee; }

    public String toString() {
        return "Livre[isbn=" + isbn + ", titre=" + titre + 
               ", auteur=" + auteur + ", annee=" + annee + "]";
    }
}