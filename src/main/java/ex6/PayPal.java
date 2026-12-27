package ex6;

public class PayPal extends Paiement {

    private String adresseEmail;

    public PayPal(String adresseEmail) {
        this.adresseEmail = adresseEmail;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement via PayPal");
        System.out.println("Adresse email : " + adresseEmail);
        System.out.println("Montant : " + montant + " DH");
        System.out.println("Transaction : " + getNumeroTransaction());
        System.out.println("Paiement effectué avec succès !");
    }
}
