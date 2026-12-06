package ex1;

public class Application {

    public static void main(String[] args) {

        // Création d'un adhérent
        Adherent adherent1 = new Adherent(
                "Tazi",
                "Walid",
                "tazi.walid@gmail.com",
                "0656175678",
                26,
                101
        );

        // Création d'un auteur
        Auteur auteur1 = new Auteur(
                "Alaoui",
                "Said",
                "alaoui@gmail.com",
                "0614257877",
                42,
                201
        );

        // Création d'un livre écrit par cet auteur
        Livre livre1 = new Livre(
                123456,
                "La Boîte à merveilles",
                auteur1
        );

        // Affichage des informations
        System.out.println("===== INFORMATIONS ADHERENT =====");
        System.out.println(adherent1);

        System.out.println("\n===== INFORMATIONS LIVRE =====");
        System.out.println(livre1);
    }
}
