import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principale : gère l'interface utilisateur en console.
 *
 * Responsabilités de cette classe (principe de séparation des responsabilités) :
 *  - Afficher les menus et messages à l'utilisateur
 *  - Lire et valider les saisies clavier
 *  - Déléguer les calculs à la classe {@link Calculateur}
 *  - Orchestrer la boucle principale du programme
 *
 * @author  BTS SIO
 * @version 1.0
 */
public class Main {

    // =========================================================================
    //  POINT D'ENTRÉE DU PROGRAMME
    // =========================================================================

    public static void main(String[] args) {

        // --- Initialisation du scanner pour lire les entrées clavier ---
        Scanner scanner = new Scanner(System.in);

        int nombre = 0; // stocke la saisie de l'utilisateur

        // --- Affichage de l'en-tête du programme ---
        afficherEnTete();

        // =====================================================================
        //  BOUCLE PRINCIPALE do...while
        //  Avantage par rapport à while : le corps s'exécute AU MOINS une fois,
        //  ce qui garantit que l'utilisateur voit toujours le menu.
        //  La boucle continue tant que l'utilisateur ne saisit pas 0.
        // =====================================================================
        do {
            System.out.println("\n" + "─".repeat(45));
            System.out.print("  Entrez un entier (0 pour quitter) : ");

            // -----------------------------------------------------------------
            //  GESTION D'ERREUR : try / catch
            //  Si l'utilisateur tape du texte (ex. "abc"), nextInt() lève une
            //  InputMismatchException. On l'attrape pour afficher un message
            //  clair et reprendre la boucle sans planter le programme.
            // -----------------------------------------------------------------
            try {
                nombre = scanner.nextInt(); // tentative de lecture d'un entier

            } catch (InputMismatchException e) {
                // Lecture du token invalide pour vider le buffer du scanner
                scanner.nextLine();
                System.out.println("  ⚠ Saisie invalide ! Veuillez entrer un nombre entier.");
                nombre = -1; // valeur sentinelle pour re-boucler proprement
                continue;    // retour immédiat au début du do...while
            }

            // -----------------------------------------------------------------
            //  CAS DE SORTIE : l'utilisateur saisit 0
            // -----------------------------------------------------------------
            if (nombre == 0) {
                break; // on sort du do...while
            }

            // -----------------------------------------------------------------
            //  ANALYSE DU NOMBRE SAISI
            // -----------------------------------------------------------------
            analyserNombre(nombre);

        } while (true); // la condition de sortie est gérée par le break ci-dessus

        // --- Message de fin et fermeture du scanner (bonne pratique) ---
        System.out.println("\n" + "═".repeat(45));
        System.out.println("  Programme terminé. À bientôt !");
        System.out.println("═".repeat(45));
        scanner.close();
    }

    // =========================================================================
    //  MÉTHODES PRIVÉES (interface utilisateur)
    //  Elles sont privées car elles ne servent qu'à cette classe.
    //  C'est l'encapsulation : on cache les détails d'implémentation.
    // =========================================================================

    /**
     * Affiche l'en-tête ASCII du programme au démarrage.
     */
    private static void afficherEnTete() {
        System.out.println("═".repeat(45));
        System.out.println("   ANALYSEUR DE PROPRIÉTÉS NUMÉRIQUES");
        System.out.println("   BTS SIO — Projet Java POO");
        System.out.println("═".repeat(45));
        System.out.println("  Ce programme analyse les propriétés");
        System.out.println("  mathématiques d'un entier saisi.");
    }

    /**
     * Orchestre l'analyse complète d'un nombre et affiche les résultats.
     *
     * Démarche :
     *  1. Test de primalité via {@link Calculateur#estPremier(int)}
     *  2. Si non premier → affichage des diviseurs via {@link Calculateur#getDiviseurs(int)}
     *
     * @param n Le nombre entier à analyser.
     */
    private static void analyserNombre(int n) {

        System.out.println("\n  ── Résultats pour : " + n + " ──");

        // --- Appel de la méthode statique de la classe Calculateur ---
        boolean premier = Calculateur.estPremier(n);

        if (premier) {
            // Cas 1 : le nombre est premier
            System.out.println("  ✔ " + n + " EST un nombre premier.");
            System.out.println("    → Ses seuls diviseurs sont 1 et lui-même.");

        } else {
            // Cas 2 : le nombre n'est PAS premier
            System.out.println("  ✘ " + n + " N'EST PAS un nombre premier.");

            // Bonus technique : récupération et affichage des diviseurs
            // getDiviseurs retourne une List<Integer> triée
            List<Integer> diviseurs = Calculateur.getDiviseurs(Math.abs(n));

            if (!diviseurs.isEmpty()) {
                System.out.print("    → Diviseurs : ");

                // Parcours de la liste avec gestion de la virgule de séparation
                for (int i = 0; i < diviseurs.size(); i++) {
                    System.out.print(diviseurs.get(i));
                    if (i < diviseurs.size() - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println(); // retour à la ligne final

                // Information supplémentaire : nombre de diviseurs
                System.out.println("    → Nombre de diviseurs : " + diviseurs.size());
            }
        }
    }
}
