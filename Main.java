import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/** Classe principale : interface utilisateur en console. */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        afficherEnTete();

        do {
            System.out.println("\n" + "─".repeat(45));
            System.out.print("  Entrez un entier (0 pour quitter) : ");

            try {
                int nombre = scanner.nextInt();
                if (nombre == 0) break;
                analyserNombre(nombre);
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("  ⚠ Saisie invalide ! Veuillez entrer un nombre entier.");
            }

        } while (true);

        System.out.println("\n" + "═".repeat(45));
        System.out.println("  Programme terminé. À bientôt !");
        System.out.println("═".repeat(45));
        scanner.close();
    }

    private static void afficherEnTete() {
        System.out.println("═".repeat(45));
        System.out.println("   ANALYSEUR DE PROPRIÉTÉS NUMÉRIQUES");
        System.out.println("   BTS SIO — Projet Java POO");
        System.out.println("═".repeat(45));
        System.out.println("  Ce programme analyse les propriétés");
        System.out.println("  mathématiques d'un entier saisi.");
    }

    private static void analyserNombre(int n) {
        System.out.println("\n  ── Résultats pour : " + n + " ──");

        if (Calculateur.estPremier(n)) {
            System.out.println("  ✔ " + n + " EST un nombre premier.");
            System.out.println("    → Ses seuls diviseurs sont 1 et lui-même.");
        } else {
            System.out.println("  ✘ " + n + " N'EST PAS un nombre premier.");
            List<Integer> diviseurs = Calculateur.getDiviseurs(Math.abs(n));
            if (!diviseurs.isEmpty()) {
                String liste = diviseurs.stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(", "));
                System.out.println("    → Diviseurs : " + liste);
                System.out.println("    → Nombre de diviseurs : " + diviseurs.size());
            }
        }
    }
}
