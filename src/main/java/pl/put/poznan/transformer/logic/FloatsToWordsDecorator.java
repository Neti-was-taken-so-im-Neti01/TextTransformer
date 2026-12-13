package pl.put.poznan.transformer.logic;

import java.util.regex.Matcher;

/**
 * Dekorator zamieniający liczby dziesiętne do części setnych na słowa.
 * @see IntegersToWordsDecorator
 */
public class FloatsToWordsDecorator extends IntegersToWordsDecorator {

    /**
     * Tworzy dekorator.
     * @param textTransform poprzednia transformacja
     */
    public FloatsToWordsDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    /**
     * Zamienia liczby dziesiętne na zapis słowny.
     * @param text tekst wejściowy
     * @return tekst po zamianie liczb
     */
    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        Matcher matcher = NUMBER.matcher(text);
        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String number = matcher.group();
            matcher.appendReplacement(result, Matcher.quoteReplacement(convert(number)));
        }

        matcher.appendTail(result);
        return result.toString();
    }

    /**
     * Zamienia pojedynczą liczbę dziesiętną na słowa.
     * @param number zapis liczby
     * @return zapis słowny lub niezmieniona liczba
     */
    private String convert(String number) {
        String[] parts = number.split("[.,]");

        if (parts.length != 2 || parts[1].length() > 2) {
            return number;
        }

        try {
            int firstPart = Integer.parseInt(parts[0]);
            int secondPart = Integer.parseInt(parts[1]);

            if (firstPart < -1000 || firstPart > 1000) {
                return number;
            }

            String words = toWords(secondPart).replaceAll("jeden$", "jedna").replaceAll("dwa$", "dwie");

            String ending = parts[1].length() == 1 ? "dziesiąt" : "setn";
            if (secondPart == 1) {
                ending += "a";
            } else if (secondPart % 10 >= 2 && secondPart % 10 <= 4 && (secondPart < 12 || secondPart > 14)) {
                ending += "e";
            } else {
                ending += "ych";
            }

            return (number.startsWith("-") ? "minus " : "") + (firstPart == 0 ? "" : toWords(Math.abs(firstPart)) + " i ") + words + " " + ending;

        } catch (NumberFormatException exception) {
            return number;
        }
    }
}