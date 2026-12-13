package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający litery na małe.
 * @see TextDecorator
 */
public class LowerDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public LowerDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Zamienia litery na małe.
     * @param text tekst wejściowy
     * @return tekst małymi literami
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);
        return text.toLowerCase();
    }
}