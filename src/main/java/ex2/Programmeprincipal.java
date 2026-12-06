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

        // Parcours du tableau
        for (Vehicule v : vehicules) {

            System.out.println("\n==============================");

            // Affichage du son spécifique
            v.emettreSon();

            // Affichage des informations
            v.afficherInformations();
        }
    }
}
