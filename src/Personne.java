public class Personne {
    // Compteur partagé entre tous les objets
    public static int nbInstances = 0;

    // Compteur propre à chaque objet
    public int nbLocal = 0;

    // Constructeur
    public Personne() {
        nbInstances++; // Compte les personnes
        nbLocal++;     //Compte l'objet seulement
    }
}