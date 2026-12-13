package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający pierwszą literę każdego wyrazu na wielką.
 * @see TextDecorator
 */
public class CapitalizeDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public CapitalizeDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Zamienia pierwsze litery wyrazów na wielkie.
     * @param text tekst wejściowy
     * @return tekst po kapitalizacji
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        String[] parts = text.split("(?<=\\s)|(?=\\s)");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (!part.isEmpty() && !Character.isWhitespace(part.charAt(0))) {
                part = part.substring(0, 1).toUpperCase() + part.substring(1);
            }
            result.append(part);
        }

        return result.toString();
    }
}