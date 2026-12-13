package pl.put.poznan.transformer.logic;

/**
 * Dekorator testowy.
 * @see TextDecorator
 */
public class TestDecorator extends TextDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public TestDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Dopisuje ciąg " abba" do tekstu.
     * @param text tekst wejściowy
     * @return tekst z dopisanym ciągiem
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        return text + " abba";
    }
}