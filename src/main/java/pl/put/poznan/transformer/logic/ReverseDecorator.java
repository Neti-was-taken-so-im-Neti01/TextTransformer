package pl.put.poznan.transformer.logic;

/**
 * Dekorator odwracający tekst z zachowaniem pozycji wielkich i małych liter.
 * @see TextDecorator
 */
public class ReverseDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public ReverseDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Odwraca tekst z zachowaniem wielkości liter na danych pozycjach.
     * @param text tekst wejściowy
     * @return odwrócony tekst
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        int[] characters = text.codePoints().toArray();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < characters.length; i++) {
            int character = characters[characters.length - 1 - i];

            if (Character.isUpperCase(characters[i])) {
                result.appendCodePoint(Character.toUpperCase(character));
            } else {
                result.appendCodePoint(Character.toLowerCase(character));
            }
        }

        return result.toString();
    }
}