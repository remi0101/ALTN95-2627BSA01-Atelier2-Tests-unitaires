package numeration;

/**
 * Épelle un nombre entier en toutes lettres, en français.
 */
public class Numeration {

    /** Mots simples : de zéro à seize, tout nombre a son propre mot. */
    private static final String[] UNITES = {
            "zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf",
            "dix", "onze", "douze", "treize", "quatorze", "quinze", "seize"
    };

    private static final String[] DIZAINES = {
            "", "dix", "vingt", "trente", "quarante", "cinquante",
            "soixante", "septante", "huitante", "nonante"
    };

    private static final int DERNIER_MOT_SIMPLE = 16;

    public String enLettres(int nombre) {
        if (nombre >= 1000) {
            int milliers = nombre / 1000;
            int reste = nombre % 1000;
            String multiplicateur = enLettres(milliers);
            if (multiplicateur.endsWith("cents")) {
                multiplicateur = multiplicateur.substring(0, multiplicateur.length() - 1);
            }
            String mille = milliers == 1 ? "mille" : multiplicateur + " mille";
            if (reste == 0) {
                return mille;
            }
            return mille + " " + enLettres(reste);
        }
        if (nombre >= 100) {
            int centaine = nombre / 100;
            int reste = nombre % 100;
            String cent = centaine == 1 ? "cent" : UNITES[centaine] + " cent";
            if (reste == 0) {
                return centaine == 1 ? cent : cent + "s";
            }
            return cent + " " + enLettres(reste);
        }
        if (nombre <= DERNIER_MOT_SIMPLE) {
            return UNITES[nombre];
        }
        String dizaine = DIZAINES[nombre / 10];
        int unite = nombre % 10;
        if (unite == 0) {
            return dizaine;
        }
        return dizaine + liaison(unite) + UNITES[unite];
    }

    /** « -et- » devant « un » (trente-et-un), simple trait d'union sinon. */
    private static String liaison(int unite) {
        return unite == 1 ? "-et-" : "-";
    }
}
