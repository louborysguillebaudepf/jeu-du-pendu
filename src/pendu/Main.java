package pendu;

import java.util.Scanner;

/**
 * Jeu du pendu en console : choix du niveau et déroulement d'une partie.
 *
 * @author lou
 */
public class Main {

    private static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        Dictionnaire dictionnaire = new Dictionnaire();
        System.out.println("=== JEU DU PENDU ===");
        System.out.println("Niveau : 1 - Facile   2 - Moyen   3 - Difficile");
        System.out.print("Ton choix : ");
        int niveau = Integer.parseInt(clavier.nextLine().trim());
        Partie partie = new Partie(dictionnaire.motAuHasard(niveau));

        while (!partie.estTerminee()) {
            System.out.println();
            System.out.println(Dessin.etape(partie.getErreurs()));
            System.out.println("Mot : " + partie.motCache());
            System.out.print("Ta lettre : ");
            char lettre = clavier.nextLine().trim().toUpperCase().charAt(0);
            if (partie.proposer(lettre) == 1) {
                System.out.println("Bien joué !");
            } else {
                System.out.println("Raté.");
            }
        }

        System.out.println(Dessin.etape(partie.getErreurs()));
        if (partie.estGagnee()) {
            System.out.println("GAGNÉ ! Le mot était " + partie.getMot());
        } else {
            System.out.println("PERDU... Le mot était " + partie.getMot());
        }
    }
}
