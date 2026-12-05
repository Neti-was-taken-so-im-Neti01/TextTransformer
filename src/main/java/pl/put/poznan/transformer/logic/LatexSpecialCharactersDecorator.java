package pl.put.poznan.transformer.logic;


/**
 * Dekorator dostosowujący znaki specjalne do formatu LaTeX.
 * Dodaje znak odwrotnego ukośnika przed znakami & oraz $.
 * Pozostałe znaki pozostają bez zmian.
 */
public class LatexSpecialCharactersDecorator extends TextDecorator {

    /**
     * Tworzy dekorator zamieniający znaki specjalne na format LaTeX
     * @param textTransform poprzednia transformacja w łańcuchu dekoratorów
     */
    public LatexSpecialCharactersDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Wykrywa i zamienia znaki specjalne na format wspierany przez LaTeX.
     * @param text tekst wejściowy
     * @return tekst z odpowiednio zamienionymi znakami specjalnymi
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        text = text.replace("&", "\\&");
        text = text.replace("$", "\\$");

        return text;
    }
}