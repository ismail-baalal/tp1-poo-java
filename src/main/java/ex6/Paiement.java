package ex6;

public abstract class Paiement {

    private static int compteur = 1;
    private int numeroTransaction;

    public Paiement() {
        this.numeroTransaction = compteur++;
    }

    public int getNumeroTransaction() {
        return numeroTransaction;
    }

    public abstract void effectuerPaiement(double montant);
}
