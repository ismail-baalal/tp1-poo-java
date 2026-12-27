package ex6;

public class Commande {

    private double montant;
    private Paiement moyenPaiement;

    public Commande(double montant, Paiement moyenPaiement) {
        this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    public void processPayment() {
        System.out.println("Traitement de la commande...");
        System.out.println("Montant de la commande : " + montant + " DH");

        moyenPaiement.effectuerPaiement(montant);
    }
}
