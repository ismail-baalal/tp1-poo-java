public class Vehicule {

    private String nom;
    private double prix;

    // Constructeur
    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    // Méthode pour émettre un son
    public void emettreSon() {
        System.out.println("Le véhicule émet un son inconnu.");
    }

    // Méthode pour afficher les informations
    public void afficherInformations() {
        System.out.println("Nom : " + nom);
        System.out.println("Prix : " + prix + " DH");
    }
}
