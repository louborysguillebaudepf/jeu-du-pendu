package pendu;

import java.text.Normalizer;
import java.util.Scanner;

/**
 * Jeu du pendu en console : menu, déroulement d'une partie et score.
 *
 * @author lou
 */
public class Main {

    private static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        Dictionnaire dictionnaire = new Dictionnaire();
        int victoires = 0;
        int defaites = 0;
        boolean rejouer = true;

        System.out.println("=== JEU DU PENDU ===");
        while (rejouer) {
            System.out.println();
            System.out.println("Niveau : 1 - Facile   2 - Moyen   3 - Difficile");
            int niveau = lireNiveau();
            Partie partie = new Partie(dictionnaire.motAuHasard(niveau));

            if (jouer(partie)) {
                victoires++;
            } else {
                defaites++;
            }
            System.out.println("Score : " + victoires + " victoire(s), " + defaites + " défaite(s)");
            rejouer = lireOuiNon("Rejouer ? (o/n) : ");
        }
        System.out.println("Merci d'avoir joué !");
    }

    /** Déroule une partie. Renvoie true si le joueur a gagné. */
    private static boolean jouer(Partie partie) {
        while (!partie.estTerminee()) {
            System.out.println();
            System.out.println(Dessin.etape(partie.getErreurs()));
            System.out.println("Mot : " + partie.motCache());
            System.out.println("Lettres proposées : " + partie.getLettresProposees()
                    + "   Essais restants : " + partie.getEssaisRestants());

            char lettre = lireLettre();
            int resultat = partie.proposer(lettre);
            if (resultat == 1) {
                System.out.println("Bien joué, " + lettre + " est dans le mot !");
            } else if (resultat == 0) {
                System.out.println("Raté, pas de " + lettre + ".");
            } else {
                System.out.println("Tu as déjà proposé " + lettre + ".");
            }
        }

        System.out.println();
        System.out.println(Dessin.etape(partie.getErreurs()));
        if (partie.estGagnee()) {
            System.out.println("GAGNÉ ! Le mot était " + partie.getMot()
                    + " (" + partie.getErreurs() + " erreur(s)).");
            return true;
        }
        System.out.println("PERDU... Le mot était " + partie.getMot() + ".");
        return false;
    }

    /** Lit une seule lettre, sans accent, en majuscule. Redemande si besoin. */
    private static char lireLettre() {
        while (true) {
            System.out.print("Ta lettre : ");
            String texte = enleverAccents(clavier.nextLine().trim()).toUpperCase();
            if (texte.length() == 1 && texte.charAt(0) >= 'A' && texte.charAt(0) <= 'Z') {
                return texte.charAt(0);
            }
            System.out.println("Tape une seule lettre, de A à Z.");
        }
    }

    private static int lireNiveau() {
        while (true) {
            System.out.print("Ton choix : ");
            String texte = clavier.nextLine().trim();
            if (texte.equals("1") || texte.equals("2") || texte.equals("3")) {
                return Integer.parseInt(texte);
            }
            System.out.println("Tape 1, 2 ou 3.");
        }
    }

    private static boolean lireOuiNon(String message) {
        while (true) {
            System.out.print(message);
            String texte = clavier.nextLine().trim().toLowerCase();
            if (texte.equals("o") || texte.equals("oui")) {
                return true;
            }
            if (texte.equals("n") || texte.equals("non")) {
                return false;
            }
            System.out.println("Réponds o ou n.");
        }
    }

    /** é -> e, à -> a, ç -> c... pour que le joueur puisse taper une lettre accentuée. */
    private static String enleverAccents(String texte) {
        return Normalizer.normalize(texte, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }
}
