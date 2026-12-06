public class Voiture extends Vehicule {

    private String modele;
    private int annee;

    // Constructeur
    public Voiture(String nom, double prix, String modele, int annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    // Redéfinition de emettreSon()
    @Override
    public void emettreSon() {
        System.out.println("La voiture vrombit.");
    }

    // Redéfinition de afficherInformations()
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Modele : " + modele);
        System.out.println("Annee : " + annee);
    }
}
