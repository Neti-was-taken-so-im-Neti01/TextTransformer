package pl.put.poznan.transformer.rest;

import java.util.regex.Pattern;

/**
 * Klasa odpowiedzialna za wykrywanie potencjalnych prób
 * SQL Injection oraz Code Injection w tekście wejściowym.
 */
public final class InjectionFilter {

    /**
     * Wzorzec wykrywający wybrane konstrukcje języka SQL.
     */
    private static final Pattern SQL_PATTERN = Pattern.compile(
            "\\b(select\\b[^;]{0,500}\\bfrom" +
                    "|insert\\s+into" +
                    "|delete\\s+from" +
                    "|drop\\s+(table|database)" +
                    "|update\\s+\\w+\\s+set" +
                    "|union\\s+(all\\s+)?select" +
                    "|alter\\s+table" +
                    "|truncate\\s+table)\\b" +
                    "|\\b(or|and)\\s+\\d+\\s*=\\s*\\d+" +
                    "|\\b(or|and)\\s+'[^']*'\\s*=\\s*'[^']*'",
            Pattern.CASE_INSENSITIVE
    );

    /**
     * Wzorzec wykrywający wybrane konstrukcje języków
     * Java, PHP, JavaScript oraz znaczniki HTML.
     */
    private static final Pattern CODE_PATTERN = Pattern.compile(
            "</?[a-z][a-z0-9:-]*(?:\\s[^<>]*)?/?>" +
                    "|<\\?php\\b" +
                    "|\\bSystem\\.out\\.print(ln)?\\s*\\(" +
                    "|\\bRuntime\\.getRuntime\\s*\\(" +
                    "|\\bpublic\\s+class\\s+\\w+" +
                    "|\\bpublic\\s+static\\s+void\\s+main\\s*\\(" +
                    "|\\bconsole\\.log\\s*\\(" +
                    "|\\b(alert|eval|exec)\\s*\\(" +
                    "|\\bdocument\\.write\\s*\\(" +
                    "|\\bjavascript\\s*:",
            Pattern.CASE_INSENSITIVE
    );

    private InjectionFilter() {
    }

    /**
     * Sprawdza występowanie składni SQL w tekście wejściowym.
     *
     * @param text tekst wejściowy
     * @return true w przypadku wykrycia potencjalnego SQL Injection
     */
    public static boolean containsSqlInjection(String text) {
        return text != null && SQL_PATTERN.matcher(text).find();
    }

    /**
     * Sprawdza występowanie składni kodu w tekście wejściowym.
     *
     * @param text tekst wejściowy
     * @return true w przypadku wykrycia potencjalnego Code Injection
     */
    public static boolean containsCodeInjection(String text) {
        return text != null && CODE_PATTERN.matcher(text).find();
    }

    /**
     * Weryfikuje tekst wejściowy pod kątem występowania
     * potencjalnych prób SQL Injection oraz Code Injection.
     *
     * @param text tekst wejściowy
     * @throws IllegalArgumentException w przypadku braku tekstu
     * lub wykrycia potencjalnego zagrożenia
     */
    public static void validate(String text) {

        if (text == null) {
            throw new IllegalArgumentException(
                    "Tekst wejściowy nie może być pusty."
            );
        }

        if (containsSqlInjection(text)) {
            throw new IllegalArgumentException(
                    "Wykryto potencjalną próbę SQL Injection."
            );
        }

        if (containsCodeInjection(text)) {
            throw new IllegalArgumentException(
                    "Wykryto potencjalną próbę Code Injection."
            );
        }
    }
}