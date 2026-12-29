package pl.put.poznan.transformer.logic;

/**
 * Klasa uruchamiająca wymyślone przez nas testy transformacji tekstu.
 * @see TextTransformer
 */
public class TestTransformer {

    /**
     * Uruchamia wszystkie wymyślone przez nas testy transformacji.
     * @param args argumenty programu
     */
    public static void main(String[] args) {
        System.out.println("--DecoratorTest--");
        DecoratorTest.run();

        System.out.println("\n--IntegersToWordsTest--");
        IntegersToWordsTest.run();

        System.out.println("\n--FloatsToWordsTest--");
        FloatsToWordsTest.run();

        System.out.println("\n--ExpandAbbreviationsTest--");
        ExpandAbbreviationsTest.run();

        System.out.println("\n--ShortenAbbreviationsTest--");
        ShortenAbbreviationsTest.run();

        System.out.println("\n--LatexSpecialCharactersTest--");
        LatexSpecialCharactersTest.run();

        System.out.println("\n--UpperTest--");
        UpperTest.run();

        System.out.println("\n--LowerTest--");
        LowerTest.run();

        System.out.println("\n--CapitalizeTest--");
        CapitalizeTest.run();

        System.out.println("\n--RemoveDuplicatesTest--");
        RemoveDuplicatesTest.run();

        System.out.println("\n--ReverseTest--");
        ReverseTest.run();

        System.out.println("\n--SortWordsTest--");
        SortWordsTest.run();
        
    }
}

/**
 * Test TextDecorator'a.
 */
class DecoratorTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        String[] transforms = {"teSt"};

        TextTransformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("Ala ma kota");
        System.out.println(result);
        
    }
}

/**
 * Test rozwijania skrótów
 */
class ExpandAbbreviationsTest {

    /**
     * Wykonuje testy transformacji.
     */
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
 * Test zwijania w skróty.
 */
class ShortenAbbreviationsTest {

    /**
     * Wykonuje testy transformacji.
     */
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

/**
 * Test IntegersToWordsDecorator'a
 */
class IntegersToWordsTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"INTEGERS_TO_WORDS"}
        );

        String[][] cases = {
                {"0, 10, 41, 50", "zero, dziesięć, czterdzieści jeden, pięćdziesiąt"},
                {"100, 101, 110, 123", "sto, sto jeden, sto dziesięć, sto dwadzieścia trzy"},
                {"999, 1000, -123, -1000", "dziewięćset dziewięćdziesiąt dziewięć, tysiąc, minus sto dwadzieścia trzy, minus tysiąc"},
                {"1001 -1001 3.14 -2,5 abc123", "1001 -1001 3.14 -2,5 abc123"},
                {"Kot Ali ma 9 żyć a jej pies 99 miesięcy.", "Kot Ali ma dziewięć żyć a jej pies dziewięćdziesiąt dziewięć miesięcy."}
        };

        for (String[] testCase : cases) {
            String input = testCase[0];
            String expected = testCase[1];
            String actual = transformer.transform(input);

            //Input, Output, Actual
            System.out.println("I: '" + input + "' \nE: '" + expected + "' \nA: '" + actual + "'");
            System.out.println(expected.equals(actual) ? "OK" : "BŁĄD");
            System.out.println();
        }
    }
}

/**
 * Test FloatsToWordsDecorator'a
 */
class FloatsToWordsTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"FLOATS_TO_WORDS"}
        );

        String[][] cases = {
                {"1.5, 2,05, -0.25", "jeden i pięć dziesiątych, dwa i pięć setnych, minus dwadzieścia pięć setnych"},
                {"1.01; 1.02; 3.14; 123; 1.234; 1001.25", "jeden i jedna setna; jeden i dwie setne; trzy i czternaście setnych; 123; 1.234; 1001.25"}
        };

        for (String[] testCase : cases) {
            String input = testCase[0];
            String expected = testCase[1];
            String actual = transformer.transform(input);

            //Input, Output, Actual
            System.out.println("I: '" + input + "' \nE: '" + expected + "' \nA: '" + actual + "'");
            System.out.println(expected.equals(actual) ? "OK" : "BŁĄD");
            System.out.println();
        }
    }
}

/**
 * Klasa testująca poprawność zamiany znaków specjalnych
 * na format LaTeX.
 */
class LatexSpecialCharactersTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"LATEX_SPECIAL_CHARACTERS"}
        );

        String[][] cases = {
                {"&", "\\&"},
                {"$", "\\$"},
                {"John Smith & Sons", "John Smith \\& Sons"},
                {"Price: $100", "Price: \\$100"},
                {"$10 & $20", "\\$10 \\& \\$20"},
                {"&&$$", "\\&\\&\\$\\$"},
                {"Ala ma kota", "Ala ma kota"},
                {"100% #test", "100% #test"},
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
 * Test usuwania sąsiadujących powtórzeń wyrazów.
 */
class RemoveDuplicatesTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"REMOVE_DUPLICATES"}
        );

        String[][] cases = {
                {"do do", "do"},
                {"do do do do", "do"},
                {"do do po po", "do po"},
                {"żółć żółć 工程師 工程師", "żółć 工程師"}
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
 * Test zamiany wszystkich liter na wielkie.
 */
class UpperTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"UPPERCASE"}
        );

        String[][] cases = {
                {"hello world", "HELLO WORLD"},
                {"Ala ma kota", "ALA MA KOTA"},
                {"hello\tworld", "HELLO\tWORLD"},
                {"hello\nworld", "HELLO\nWORLD"},
                {"Piękny słoneczny dzień", "PIĘKNY SŁONECZNY DZIEŃ"},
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
 * Test zamiany wszystkich liter na małe.
 */
class LowerTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"LOWERCASE"}
        );

        String[][] cases = {
                {"HELLO WORLD", "hello world"},
                {"Ala Ma Kota", "ala ma kota"},
                {"HELLO\tWORLD", "hello\tworld"},
                {"HELLO\nWORLD", "hello\nworld"},
                {"PIĘKNY SŁONECZNY DZIEŃ", "piękny słoneczny dzień"},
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
 * Test zamiany pierwszej litery każdego wyrazu na wielką.
 */
class CapitalizeTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"CAPITALIZE"}
        );

        String[][] cases = {
                {"hello world", "Hello World"},
                {"ala ma kota", "Ala Ma Kota"},
                {"  hello    world", "  Hello    World"},
                {"hello\tworld", "Hello\tWorld"},
                {"hello\nworld", "Hello\nWorld"},
                {"  hello\t  world\njava  ", "  Hello\t  World\nJava  "},
                {"piękny słoneczny dzień", "Piękny Słoneczny Dzień"},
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
 * Test odwracania tekstu z zachowaniem pozycji wielkich i małych liter.
 */
class ReverseTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"REVERSE"}
        );

        String[][] cases = {
                {"MirEk", "KerIm"},
                {"Hello", "Olleh"},
                {"ABC", "CBA"},
                {"abc", "cba"},
                {"Ala ma kota", "Atok am ala"},
                {"hello\tworld", "dlrow\tolleh"},
                {"hellO\nworld", "dlroW\nolleh"},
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
 * Test sortowania wyrazów.
 */
class SortWordsTest {

    /**
     * Wykonuje testy transformacji.
     */
    public static void run() {
        TextTransformer transformer = new TextTransformer(
                new String[]{"SORT_WORDS"}
        );

        String[][] cases = {
                {"krokodyl kot ja pies", "ja kot pies krokodyl"},
                {"zoo ala dom", "ala dom zoo"},
                {"kot kos koc", "koc kos kot"},
                {"Żuk Ząb ćma", "ćma Ząb Żuk"},
                {"pies 123 7 42", "7 42 123 pies"},
                {"kot! & $10", "& $10 kot!"},
                {"kot kot ja", "ja kot kot"},
                {"pies\tkot\nja", "ja\tkot\npies"},
                {"warcaby kot 1 noc a pracuje", "1 a kot noc pracuje warcaby"},
                {"", ""},
                {"   ", "   "}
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