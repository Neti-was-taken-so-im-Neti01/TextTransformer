package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający wszystkie litery tekstu na wielkie.
 * @see TextDecorator
 */
public class UpperDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public UpperDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Zamienia litery na wielkie.
     * @param text tekst wejściowy
     * @return tekst wielkimi literami
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);
        return text.toUpperCase();
    }
}