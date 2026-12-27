package ex6;

public class CarteCredit extends Paiement {

    private String numeroCarte;

    public CarteCredit(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement par carte bancaire");
        System.out.println("Numéro de carte : " + numeroCarte);
        System.out.println("Montant : " + montant + " DH");
        System.out.println("Transaction : " + getNumeroTransaction());
        System.out.println("Paiement effectué avec succès !");
    }
}
