package pl.put.poznan.transformer.logic;

/**
 * Klasa bazowa dekoratorów.
 * @see TextTransform
 */
public abstract class TextDecorator implements TextTransform {

    /**
     * Poprzednia transformacja.
     */
    protected TextTransform textTransform;

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public TextDecorator(TextTransform textTransform) {
        this.textTransform = textTransform;
    }
}
