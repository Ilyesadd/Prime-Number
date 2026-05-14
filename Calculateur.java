import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Méthodes utilitaires de calcul (classe non instanciable). */
public class Calculateur {

    private Calculateur() {}

    /**
     * @return true si n est un nombre premier, false sinon.
     */
    public static boolean estPremier(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        int limite = (int) Math.sqrt(n);
        for (int i = 3; i <= limite; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * @return la liste triée des diviseurs de n (n > 0).
     */
    public static List<Integer> getDiviseurs(int n) {
        List<Integer> diviseurs = new ArrayList<>();
        if (n <= 0) return diviseurs;

        for (int i = 1; i <= (int) Math.sqrt(n); i++) {
            if (n % i == 0) {
                diviseurs.add(i);
                if (i != n / i) diviseurs.add(n / i);
            }
        }

        Collections.sort(diviseurs);
        return diviseurs;
    }
}
