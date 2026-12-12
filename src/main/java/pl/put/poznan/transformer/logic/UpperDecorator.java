package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający wszystkie litery na wielkie.
 */
public class UpperDecorator extends TextDecorator {

    public UpperDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    @Override
    public String transform(String text) {
        text = textTransform.transform(text);
        return text.toUpperCase();
    }
}