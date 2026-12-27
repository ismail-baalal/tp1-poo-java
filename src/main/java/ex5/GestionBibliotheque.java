package ex5;

public class GestionBibliotheque {

    public static void main(String[] args) {

        // Création des livres et des DVD
        Livre livre1 = new Livre("La Boîte à merveilles", "Ahmed Sefrioui");
        Livre livre2 = new Livre("Le Pain nu", "Mohamed Choukri");

        DVD dvd1 = new DVD("The Social Network", "David Fincher");
        DVD dvd2 = new DVD("Steve Jobs", "Danny Boyle");

        // Création d'un utilisateur
        Utilisateur utilisateur = new Utilisateur("Youssef");

        // Emprunt des objets
        System.out.println("GESTION DES EMPRUNTS");
        System.out.println("------------------------------");

        System.out.println("\nEmprunt des livres et des DVD");
        System.out.println("------------------------------");

        utilisateur.emprunterObjet(livre1);
        utilisateur.emprunterObjet(livre2);
        utilisateur.emprunterObjet(dvd1);
        utilisateur.emprunterObjet(dvd2);

        // Retour de certains objets
        System.out.println("Retour des objets");
        System.out.println("------------------------------");

        livre1.retourner();
        System.out.println();

        dvd1.retourner();
        System.out.println();

        System.out.println("Fin de la gestion des emprunts.");
    }
}
