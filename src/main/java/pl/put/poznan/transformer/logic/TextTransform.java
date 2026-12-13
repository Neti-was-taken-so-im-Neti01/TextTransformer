package pl.put.poznan.transformer.logic;

/**
 * Interfejs dla wszystkich klas odpowiedzialnych za transformacje tekstu.
 * Dzięki niemu obiekt bazowy i dekoratory mogą być używane w ten sam sposób.
 * @see TextDecorator
 * @see BasicTextTransform
 */
public interface TextTransform {
    /**
     * Wykonuje transformację tekstu.
     * @param text tekst wejściowy
     * @return tekst po transformacji
     */
    String transform(String text);
}