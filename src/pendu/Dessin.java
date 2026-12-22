package pendu;

/**
 * Dessins du pendu en ASCII, du début (0 erreur) à la fin (6 erreurs).
 *
 * @author lou
 */
public class Dessin {

    private static final String[] ETAPES = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    /** Nombre d'erreurs avant de perdre. */
    public static final int ERREURS_MAX = ETAPES.length - 1;

    /** Renvoie le dessin correspondant au nombre d'erreurs. */
    public static String etape(int erreurs) {
        if (erreurs > ERREURS_MAX) {
            erreurs = ERREURS_MAX;
        }
        return ETAPES[erreurs];
    }
}
