package pl.put.poznan.transformer.logic;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Dekorator sortujący wyrazy według długości, a następnie alfabetycznie.
 * @see TextDecorator
 */
public class SortWordsDecorator extends TextDecorator {

    private static final Pattern WORD = Pattern.compile("\\S+", Pattern.UNICODE_CHARACTER_CLASS);

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public SortWordsDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Sortuje wyrazy według długości i kolejności alfabetycznej.
     * @param text tekst wejściowy
     * @return tekst z posortowanymi wyrazami
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        List<String> words = new ArrayList<>();
        Matcher matcher = WORD.matcher(text);

        while (matcher.find()) {
            words.add(matcher.group());
        }

        Collator collator = Collator.getInstance(Locale.forLanguageTag("pl-PL"));

        collator.setStrength(Collator.SECONDARY);

        words.sort(Comparator.comparingInt((String word) -> word.codePointCount(0, word.length())).thenComparing(collator));

        Iterator<String> sorted = words.iterator();
        matcher.reset();

        return matcher.replaceAll(match ->
                Matcher.quoteReplacement(sorted.next()));
    }
}