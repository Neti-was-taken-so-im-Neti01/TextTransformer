package pl.put.poznan.transformer.logic;

/**
 * Dekorator zamieniający wybrane wyrażenia na skróty.
 * @see TextDecorator
 */
public class ShortenAbbreviationsDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public ShortenAbbreviationsDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Skraca wybrane wyrażenia z zachowaniem wielkości liter.
     * @param text tekst wejściowy
     * @return tekst ze skrótami
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        text = text.replaceAll("(?U)\\bprofesor\\b\\.?", "prof.");
        text = text.replaceAll("(?U)\\bProfesor\\b\\.?", "Prof.");
        text = text.replaceAll("(?U)\\bPROFESOR\\b\\.?", "PROF.");

        text = text.replaceAll("(?U)\\bdoktor\\b", "dr");
        text = text.replaceAll("(?U)\\bDoktor\\b", "Dr");
        text = text.replaceAll("(?U)\\bDOKTOR\\b", "DR");

        text = text.replaceAll("(?U)\\bna przykład\\b\\.?", "np.");
        text = text.replaceAll("(?U)\\bNa przykład\\b\\.?", "Np.");
        text = text.replaceAll("(?U)\\bNA PRZYKŁAD\\b\\.?", "NP.");

        text = text.replaceAll("(?U)\\bi tym podobne\\b\\.?", "itp.");
        text = text.replaceAll("(?U)\\bI tym podobne\\b\\.?", "Itp.");
        text = text.replaceAll("(?U)\\bI TYM PODOBNE\\b\\.?", "ITP.");

        return text;
    }
}