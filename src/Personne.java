public class Personne {
    // Compteur partagé entre tous les objets
    public static int nbInstances = 0;

    // Compteur propre à chaque objet
    public int nbLocal = 0;

    public Personne() {
        nbInstances++;
        nbLocal++;
    }
}