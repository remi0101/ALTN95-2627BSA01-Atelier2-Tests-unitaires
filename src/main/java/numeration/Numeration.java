package numeration;

/**
 * Épelle un nombre entier en toutes lettres, en français.
 */
public class Numeration {

    private static final String[] UNITES = {
            "zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf",
            "dix", "onze", "douze", "treize", "quatorze", "quinze", "seize"
    };

    private static final String[] DIZAINES = {
            "", "dix", "vingt", "trente", "quarante", "cinquante",
            "soixante", "septante", "huitante", "nonante"
    };

    public String enLettres(int nombre) {
        if (nombre < 17) {
            return UNITES[nombre];
        }
        if (nombre < 20) {
            return "dix-" + UNITES[nombre - 10];
        }
        if (nombre % 10 == 0) {
            return DIZAINES[nombre / 10];
        }
        if (nombre % 10 == 1) {
            return DIZAINES[nombre / 10] + "-et-un";
        }
        return DIZAINES[nombre / 10] + "-" + UNITES[nombre % 10];
    }
}
