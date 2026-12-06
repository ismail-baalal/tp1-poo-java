package ex1;

public class Livre {

    private int ISBN;
    private String titre;
    private Auteur auteur;

    // Constructeur
    public Livre(int ISBN, String titre, Auteur auteur) {
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public String toString() {
        return "ISBN : " + ISBN +
                "\nTitre : " + titre +
                "\nInformations de l'auteur : \n" + auteur;
    }
}
