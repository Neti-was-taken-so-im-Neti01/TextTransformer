package pl.put.poznan.transformer.logic;

/**
 * Podstawowa transformacja, która nie wykonuje żadnej transformacji.
 * Na niej budowany jest łańcuch dekoratorów.
 * @see TextTransform
 */
public class BasicTextTransform implements TextTransform {

    /**
     * Zwraca niezmieniony tekst.
     * @param text tekst wejściowy
     * @return niezmieniony tekst
     */
    @Override
    public String transform(String text) {
        return text;
    }
}