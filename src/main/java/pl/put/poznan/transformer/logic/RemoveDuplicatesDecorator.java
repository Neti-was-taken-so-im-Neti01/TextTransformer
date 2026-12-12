package pl.put.poznan.transformer.logic;

import java.util.regex.Pattern;

/**
 * Usuwa powtarzające się wyrazy występujące bezpośrednio obok siebie.
 */
public class RemoveDuplicatesDecorator extends TextDecorator {

    private static final Pattern DUPLICATES = Pattern.compile("(?U)\\b(\\w+)(?:\\s+\\1\\b)+");

    public RemoveDuplicatesDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        return DUPLICATES.matcher(text).replaceAll("$1");
    }
}