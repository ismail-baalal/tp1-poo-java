package ex3;

public class GestionSalairesApp {

    public static void main(String[] args) {

        // Création d'un ingénieur
        Ingenieur ingenieur = new Ingenieur(
                "Alami", "Youssef",
                "youssef@gmail.com", "0612345678",
                10000, "Développement Java"
        );

        // Création d'un manager
        Manager manager = new Manager(
                "Karimi", "Sara",
                "sara@gmail.com", "0623456789",
                15000, "Informatique"
        );

        // Présentation de l'application
        System.out.println("GESTION DES SALAIRES");
        System.out.println("------------------------------");

        // Informations de l'ingénieur
        System.out.println("\nInformations de l'ingénieur");
        System.out.println("------------------------------");
        System.out.println("Nom : " + ingenieur.getNom());
        System.out.println("Prénom : " + ingenieur.getPrenom());
        System.out.println("Spécialité : " + ingenieur.getSpecialite());
        System.out.println("Salaire normal : " + ingenieur.getSalaire() + " DH");
        System.out.println("Salaire après augmentation : "
                + ingenieur.calculerSalire() + " DH");

        // Informations du manager
        System.out.println("\nInformations du manager");
        System.out.println("------------------------------");
        System.out.println("Nom : " + manager.getNom());
        System.out.println("Prénom : " + manager.getPrenom());
        System.out.println("Service : " + manager.getService());
        System.out.println("Salaire normal : " + manager.getSalaire() + " DH");
        System.out.println("Salaire après augmentation : "
                + manager.calculerSalire() + " DH");

        System.out.println("\nFin de la présentation.");
    }
}
