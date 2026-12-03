package numeration;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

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
    private static final int CENT = 100;
    private static final int MILLE = 1000;

    private final Set<Variante> variantes = EnumSet.noneOf(Variante.class);

    public Numeration(Variante... variantes) {
        this.variantes.addAll(List.of(variantes));
    }

    public String enLettres(int nombre) {
        return enLettres(nombre, true);
    }

    /**
     * @param accord faux quand le nombre multiplie « mille » : « cent » et « quatre-vingt »
     *               restent alors invariables (deux cent mille, quatre-vingt mille).
     */
    private String enLettres(int nombre, boolean accord) {
        if (nombre >= MILLE) {
            return multiple(nombre, MILLE, "mille", false);
        }
        if (nombre >= CENT) {
            return multiple(nombre, CENT, "cent", accord);
        }
        return moinsDeCent(nombre, accord);
    }

    /** Épelle « [multiplicateur] mot[s] [reste] », ex. trois cent vingt-et-un, deux mille. */
    private String multiple(int nombre, int base, String mot, boolean pluriel) {
        int multiplicateur = nombre / base;
        int reste = nombre % base;
        String tete = multiplicateur == 1 ? mot : enLettres(multiplicateur, false) + " " + mot;
        if (reste == 0) {
            return pluriel && multiplicateur > 1 ? tete + "s" : tete;
        }
        return tete + " " + enLettres(reste);
    }

    private String moinsDeCent(int nombre, boolean accord) {
        if (nombre <= DERNIER_MOT_SIMPLE) {
            return UNITES[nombre];
        }
        if (variantes.contains(Variante.SOIXANTE_DIX) && nombre >= 70 && nombre < 80) {
            return "soixante" + (nombre == 71 ? "-et-" : "-") + moinsDeCent(nombre - 60, true);
        }
        if (variantes.contains(Variante.QUATRE_VINGTS) && nombre >= 80 && nombre < 90) {
            if (nombre == 80) {
                return accord ? "quatre-vingts" : "quatre-vingt";
            }
            return "quatre-vingt-" + UNITES[nombre - 80];
        }
        if (variantes.contains(Variante.QUATRE_VINGT_DIX) && nombre >= 90) {
            return "quatre-vingt-" + moinsDeCent(nombre - 80, true);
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
