package numeration;

/**
 * Épelle un nombre entier en toutes lettres, en français.
 */
public class Numeration {

    private static final String[] UNITES = {
            "zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf",
            "dix", "onze", "douze", "treize", "quatorze", "quinze", "seize"
    };

    public String enLettres(int nombre) {
        if (nombre < 17) {
            return UNITES[nombre];
        }
        return "dix-" + UNITES[nombre - 10];
    }
}
