package numeration;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class NumerationTest {

    private final Numeration numeration = new Numeration();

    @ParameterizedTest
    @CsvSource({
            "0, zéro", "1, un", "2, deux", "3, trois", "4, quatre", "5, cinq", "6, six",
            "7, sept", "8, huit", "9, neuf", "10, dix", "11, onze", "12, douze",
            "13, treize", "14, quatorze", "15, quinze", "16, seize"
    })
    void epelleLesNombresDeZeroASeize(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({"17, dix-sept", "18, dix-huit", "19, dix-neuf"})
    void epelleLesNombresDeDixSeptADixNeuf(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "20, vingt", "30, trente", "40, quarante", "50, cinquante",
            "60, soixante", "70, septante", "80, huitante", "90, nonante"
    })
    void epelleLesDizainesRondes(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "22, vingt-deux", "37, trente-sept", "45, quarante-cinq", "58, cinquante-huit",
            "69, soixante-neuf", "76, septante-six", "83, huitante-trois", "99, nonante-neuf"
    })
    void epelleLesDizainesComposees(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "21, vingt-et-un", "31, trente-et-un", "41, quarante-et-un", "51, cinquante-et-un",
            "61, soixante-et-un", "71, septante-et-un", "81, huitante-et-un", "91, nonante-et-un"
    })
    void epelleLesDizainesEtUn(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "100, cent", "101, cent un", "110, cent dix", "117, cent dix-sept",
            "121, cent vingt-et-un", "171, cent septante-et-un", "199, cent nonante-neuf"
    })
    void epelleLesNombresDeCentACentQuatreVingtDixNeuf(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "200, deux cents", "300, trois cents", "900, neuf cents",
            "201, deux cent un", "321, trois cent vingt-et-un", "580, cinq cent huitante",
            "999, neuf cent nonante-neuf"
    })
    void epelleLesAutresCentainesAvecLePlurielDeCent(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "1000, mille", "1001, mille un", "1999, mille neuf cent nonante-neuf",
            "2000, deux mille", "2021, deux mille vingt-et-un", "3200, trois mille deux cents",
            "9999, neuf mille neuf cent nonante-neuf"
    })
    void epelleLesNombresDeMilleANeufMilleNeufCentNonanteNeuf(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "10000, dix mille", "21000, vingt-et-un mille", "80000, huitante mille",
            "99999, nonante-neuf mille neuf cent nonante-neuf",
            "100000, cent mille", "101000, cent un mille", "200000, deux cent mille",
            "300001, trois cent mille un",
            "999999, neuf cent nonante-neuf mille neuf cent nonante-neuf"
    })
    void epelleLesDizainesEtCentainesDeMilliers(int nombre, String attendu) {
        assertThat(numeration.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "70, soixante-dix", "71, soixante-et-onze", "72, soixante-douze",
            "77, soixante-dix-sept", "79, soixante-dix-neuf", "170, cent soixante-dix",
            "71000, soixante-et-onze mille"
    })
    void optionSoixanteDix(int nombre, String attendu) {
        Numeration soixanteDix = new Numeration(Variante.SOIXANTE_DIX);

        assertThat(soixanteDix.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "80, quatre-vingts", "81, quatre-vingt-un", "85, quatre-vingt-cinq",
            "180, cent quatre-vingts", "280, deux cent quatre-vingts",
            "80000, quatre-vingt mille"
    })
    void optionQuatreVingts(int nombre, String attendu) {
        Numeration quatreVingts = new Numeration(Variante.QUATRE_VINGTS);

        assertThat(quatreVingts.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "90, quatre-vingt-dix", "91, quatre-vingt-onze", "97, quatre-vingt-dix-sept",
            "99, quatre-vingt-dix-neuf", "190, cent quatre-vingt-dix"
    })
    void optionQuatreVingtDix(int nombre, String attendu) {
        Numeration quatreVingtDix = new Numeration(Variante.QUATRE_VINGT_DIX);

        assertThat(quatreVingtDix.enLettres(nombre)).isEqualTo(attendu);
    }

    @ParameterizedTest
    @CsvSource({
            "71, soixante-et-onze", "80, quatre-vingts", "91, quatre-vingt-onze",
            "1980, mille neuf cent quatre-vingts", "1997, mille neuf cent quatre-vingt-dix-sept"
    })
    void toutesLesOptionsDonnentLaFormulationDeFrance(int nombre, String attendu) {
        Numeration france = new Numeration(
                Variante.SOIXANTE_DIX, Variante.QUATRE_VINGTS, Variante.QUATRE_VINGT_DIX);

        assertThat(france.enLettres(nombre)).isEqualTo(attendu);
    }
}
