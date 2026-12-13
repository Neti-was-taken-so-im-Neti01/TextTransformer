package pl.put.poznan.transformer.logic;


/**
 * Dekorator dostosowujący znaki specjalne do formatu LaTeX.
 * Dodaje znak odwrotnego ukośnika przed znakami {@code &} oraz {@code $}.
 * Pozostałe znaki pozostają bez zmian.
 * @see TextDecorator
 */
public class LatexSpecialCharactersDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public LatexSpecialCharactersDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Dodaje odwrotny ukośnik przed znakami {@code &} i {@code $}.
     * @param text tekst wejściowy
     * @return tekst dostosowany do formatu LaTeX
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        text = text.replace("&", "\\&");
        text = text.replace("$", "\\$");

        return text;
    }
}