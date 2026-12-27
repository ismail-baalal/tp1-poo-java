package ex6;

public class GestionPaiementApp {

    public static void main(String[] args) {

        // Création des moyens de paiement
        Paiement carte = new CarteCredit("**** **** **** 4582");
        Paiement paypal = new PayPal("Yassine@devmaroc.ma");

        // Création des commandes
        Commande commande1 = new Commande(2450, carte);
        Commande commande2 = new Commande(1250, paypal);

        // Présentation de l'application
        System.out.println("GESTION DES PAIEMENTS");
        System.out.println("------------------------------");

        // Paiement par carte bancaire
        System.out.println("\nPaiement n°1 : Carte bancaire");
        System.out.println("------------------------------");
        commande1.processPayment();

        // Paiement par PayPal
        System.out.println("\nPaiement n°2 : PayPal");
        System.out.println("------------------------------");
        commande2.processPayment();

        System.out.println("\nFin du traitement des paiements.");
    }
}
