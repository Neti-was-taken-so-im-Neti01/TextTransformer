package pl.put.poznan.transformer.logic;

import java.util.regex.Pattern;

/**
 * Dekorator usuwający sąsiadujące powtórzenia wyrazów.
 * @see TextDecorator
 */
public class RemoveDuplicatesDecorator extends TextDecorator {

    /**
     * Wzorzec wykrywający powtarzające się wyrazy.
     */
    private static final Pattern DUPLICATES = Pattern.compile("(?U)(?<!\\S)(\\S+)(?:\\s+\\1(?!\\S))+");
    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public RemoveDuplicatesDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Usuwa sąsiadujące powtórzenia wyrazów
     * @param text tekst wejściowy
     * @return tekst bez sąsiadujących powtórzeń
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        return DUPLICATES.matcher(text).replaceAll("$1");
    }
}