public class Programmeprincipal {

    public static void main(String[] args) {

        // Création des objets
        Voiture voiture = new Voiture(
                "Voiture",
                150000,
                "Dacia Logan",
                2024
        );

        Moto moto = new Moto(
                "Moto",
                45000,
                "Yamaha",
                125
        );

        Avion avion = new Avion(
                "Avion",
                250000000,
                "Royal Air Maroc",
                900
        );

        // Tableau polymorphique
        Vehicule[] vehicules = {voiture, moto, avion};

        System.out.println("PRESENTATION DES VEHICULES");
        System.out.println("------------------------------");

        int numero = 1;

        for (Vehicule v : vehicules) {

            System.out.println("\nVéhicule n°" + numero);
            System.out.println("------------------------------");

            System.out.println("Informations :");
            v.afficherInformations();

            System.out.print("Son émis : ");
            v.emettreSon();

            numero++;
        }

        System.out.println("\nFin de la présentation.");
    }
}
