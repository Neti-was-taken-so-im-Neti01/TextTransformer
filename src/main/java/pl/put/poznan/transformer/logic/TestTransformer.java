package pl.put.poznan.transformer.logic;


// Klasa służąca do wykonywania testów
public class TestTransformer {

    public static void main(String[] args) {

        String[] transforms = {"teSt"};

        TextTransformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("Ala ma kota");

        System.out.println("\n--ExpandAbbreviationsTest--");
        ExpandAbbreviationsTest.run();

        System.out.println("\n--ShortenAbbreviationsTest--");
        ShortenAbbreviationsTest.run();
        System.out.println(result);
    }
}

/**
 * Test rozwijania skrótów
 */
class ExpandAbbreviationsTest {

    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"EXPAND_ABBREVIATIONS"}
        );

        String[][] cases = {
                {"prof.", "profesor"},
                {"dr", "doktor"},
                {"np.", "na przykład"},
                {"itp.", "i tym podobne"},
                {"Np.", "Na przykład"},
                {"PROF. DR", "PROFESOR DOKTOR"},
                {"Pan Prof. spóźnił się na zajęcia",
                        "Pan Profesor spóźnił się na zajęcia"},
                {"droga drzewo adres", "droga drzewo adres"},
                {"", ""}
        };

        for (String[] testCase : cases) {
            String input = testCase[0];
            String expected = testCase[1];
            String actual = transformer.transform(input);

            System.out.println("I: '" + input + "' \nE: '" + expected + "' \nA: '" + actual + "'");
            System.out.println(expected.equals(actual) ? "OK" : "BŁĄD");
            System.out.println();
        }
    }
}

/**
 * Test zwijania w skróty
 */
class ShortenAbbreviationsTest {

    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"SHORTEN_ABBREVIATIONS"}
        );

        String[][] cases = {
                {"profesor", "prof."},
                {"doktor", "dr"},
                {"na przykład", "np."},
                {"i tym podobne", "itp."},
                {"Na przykład", "Np."},
                {"PROFESOR DOKTOR", "PROF. DR"},
                {"Pan Profesor spóźnił się na zajęcia",
                        "Pan Prof. spóźnił się na zajęcia"},
                {"profesorka doktorat", "profesorka doktorat"},
                {"To profesor.", "To prof."},
                {"", ""}
        };

        for (String[] testCase : cases) {
            String input = testCase[0];
            String expected = testCase[1];
            String actual = transformer.transform(input);

            System.out.println("I: '" + input + "' \nE: '" + expected + "' \nA: '" + actual + "'");
            System.out.println(expected.equals(actual) ? "OK" : "BŁĄD");
            System.out.println();
        }
    }
}