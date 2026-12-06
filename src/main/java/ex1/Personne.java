package ex1;

public class Personne {

    private String nom;
    private String prenom;
    private String email;
    private String tel;
    private int age;

    // Constructeur
    public Personne(String nom, String prenom, String email, String tel, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    // Redéfinition de toString()
    @Override
    public String toString() {
        return "Nom : " + nom +
                "\nPrenom : " + prenom +
                "\nEmail : " + email +
                "\nTelephone : " + tel +
                "\nAge : " + age;
    }
}
