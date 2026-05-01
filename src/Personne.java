public class Personne {
    // Compteur partagé entre tous les objets
    public static int nbInstances;

    // Compteur propre à chaque objet
    public int nbLocal;

    public Personne() {
        nbInstances++;
        nbLocal++;
    }
}