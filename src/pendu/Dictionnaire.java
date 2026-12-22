package pendu;

import java.util.Random;

/**
 * Listes de mots du jeu, rangées par niveau de difficulté.
 *
 * @author lou
 */
public class Dictionnaire {

    private static final String[] FACILE = {
        "CHAT", "LUNE", "PAIN", "VELO", "ROSE", "LAIT", "JOUR", "BATEAU",
        "TABLE", "POMME", "FLEUR", "SOLEIL"
    };
    private static final String[] MOYEN = {
        "ORDINATEUR", "GUITARE", "MONTAGNE", "CHOCOLAT", "VACANCES", "ELEPHANT",
        "TELEPHONE", "PAPILLON", "BIBLIOTHEQUE", "CROISSANT"
    };
    private static final String[] DIFFICILE = {
        "XYLOPHONE", "KAYAK", "WHISKY", "ZIGZAG", "JUKEBOX", "QUARTZ",
        "PNEUMONIE", "LABYRINTHE", "RYTHME", "OXYGENE"
    };

    private Random hasard = new Random();

    /** Renvoie un mot au hasard. niveau : 1 = facile, 2 = moyen, 3 = difficile. */
    public String motAuHasard(int niveau) {
        String[] liste = FACILE;
        if (niveau == 2) {
            liste = MOYEN;
        } else if (niveau == 3) {
            liste = DIFFICILE;
        }
        return liste[hasard.nextInt(liste.length)];
    }
}
