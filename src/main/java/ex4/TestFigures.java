package ex4;

public class TestFigures {

    public static void main(String[] args) {

        // Création des figures
        Figure cercle = new Cercle("Cercle", 4.5);

        Figure rectangle = new Rectangle("Rectangle", 7.5, 3.2);

        // Présentation de l'application
        System.out.println("CALCUL DES FIGURES GEOMETRIQUES");
        System.out.println("------------------------------");

        // Informations du cercle
        System.out.println("\nDétails du cercle");
        System.out.println("------------------------------");
        cercle.afficherDetails();

        // Informations du rectangle
        System.out.println("\nDétails du rectangle");
        System.out.println("------------------------------");
        rectangle.afficherDetails();

        System.out.println("\nFin des calculs.");
    }
}
