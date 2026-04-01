import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitaire contenant les méthodes de calcul mathématique.
 * Principe d'encapsulation : on regroupe ici toute la logique algorithmique,
 * séparée de l'interface utilisateur (classe Main).
 *
 * @author  BTS SIO
 * @version 1.0
 */
public class Calculateur {

    // -------------------------------------------------------------------------
    // Constructeur privé : cette classe n'a pas vocation à être instanciée.
    // Toutes ses méthodes sont statiques (méthodes de service / utilitaires).
    // -------------------------------------------------------------------------
    private Calculateur() {}

    /**
     * Vérifie si un entier est un nombre premier.
     *
     * Optimisation clé : on ne teste les diviseurs que jusqu'à √n.
     * Pourquoi ? Si n = a × b avec a ≤ b, alors a ≤ √n.
     * Inutile d'aller plus loin, ce qui réduit drastiquement le nombre
     * d'itérations (O(√n) au lieu de O(n)).
     *
     * Cas particuliers traités :
     *  - n ≤ 1  → non premier par définition mathématique
     *  - n == 2 → seul nombre pair premier
     *  - n pair → immédiatement non premier (évite la boucle)
     *
     * @param n Le nombre entier à tester.
     * @return  {@code true} si n est premier, {@code false} sinon.
     */
    public static boolean estPremier(int n) {

        // --- Cas particuliers ---
        if (n <= 1) return false; // 0 et 1 ne sont pas premiers
        if (n == 2) return true;  // 2 est le seul nombre premier pair
        if (n % 2 == 0) return false; // tout autre pair n'est pas premier

        // --- Boucle optimisée : on teste uniquement les diviseurs impairs ---
        // Math.sqrt(n) : on calcule la racine carrée une seule fois avant la boucle
        int limite = (int) Math.sqrt(n);

        for (int i = 3; i <= limite; i += 2) { // +2 pour sauter les pairs
            if (n % i == 0) {
                return false; // on a trouvé un diviseur → n n'est pas premier
            }
        }

        return true; // aucun diviseur trouvé → n est premier
    }

    /**
     * Calcule et retourne la liste de tous les diviseurs d'un entier n.
     *
     * Un diviseur d de n vérifie : n % d == 0.
     * On inclut 1 et n lui-même (diviseurs triviaux).
     *
     * Optimisation identique : on ne parcourt que jusqu'à √n,
     * puis on ajoute le diviseur complémentaire (n / i) si différent.
     *
     * @param n Le nombre dont on cherche les diviseurs (doit être > 0).
     * @return  Une liste triée des diviseurs de n.
     */
    public static List<Integer> getDiviseurs(int n) {

        List<Integer> diviseurs = new ArrayList<>();

        if (n <= 0) return diviseurs; // sécurité : on retourne une liste vide

        // On parcourt de 1 jusqu'à √n
        for (int i = 1; i <= (int) Math.sqrt(n); i++) {
            if (n % i == 0) {
                diviseurs.add(i);           // diviseur i
                if (i != n / i) {           // évite le doublon si i == √n exact
                    diviseurs.add(n / i);   // diviseur complémentaire
                }
            }
        }

        // Tri croissant pour un affichage propre
        java.util.Collections.sort(diviseurs);

        return diviseurs;
    }
}
