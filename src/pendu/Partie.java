package pendu;

/**
 * Une partie de pendu : le mot à trouver, les lettres proposées et les erreurs.
 *
 * @author lou
 */
public class Partie {

    private String mot;
    private String lettresProposees;
    private int erreurs;

    public Partie(String mot) {
        this.mot = mot;
        this.lettresProposees = "";
        this.erreurs = 0;
    }

    /**
     * Propose une lettre.
     * Renvoie 1 si elle est dans le mot, 0 si elle n'y est pas,
     * -1 si elle a déjà été proposée.
     */
    public int proposer(char lettre) {
        if (lettresProposees.indexOf(lettre) >= 0) {
            return -1;
        }
        lettresProposees = lettresProposees + lettre;
        if (mot.indexOf(lettre) >= 0) {
            return 1;
        }
        erreurs++;
        return 0;
    }

    /** Le mot avec des tirets pour les lettres pas encore trouvées : C _ A _ */
    public String motCache() {
        String resultat = "";
        for (int i = 0; i < mot.length(); i++) {
            char c = mot.charAt(i);
            if (lettresProposees.indexOf(c) >= 0) {
                resultat = resultat + c + " ";
            } else {
                resultat = resultat + "_ ";
            }
        }
        return resultat.trim();
    }

    public boolean estGagnee() {
        for (int i = 0; i < mot.length(); i++) {
            if (lettresProposees.indexOf(mot.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    public boolean estPerdue() {
        return erreurs >= Dessin.ERREURS_MAX;
    }

    public boolean estTerminee() {
        return estGagnee() || estPerdue();
    }

    public int getErreurs() {
        return erreurs;
    }

    public int getEssaisRestants() {
        return Dessin.ERREURS_MAX - erreurs;
    }

    public String getLettresProposees() {
        return lettresProposees;
    }

    public String getMot() {
        return mot;
    }
}
