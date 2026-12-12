package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający wszystkie litery na małe.
 */
public class LowerDecorator extends TextDecorator {

    public LowerDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    @Override
    public String transform(String text) {
        text = textTransform.transform(text);
        return text.toLowerCase();
    }
}