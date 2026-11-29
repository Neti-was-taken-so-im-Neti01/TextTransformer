package pl.put.poznan.transformer.logic;

public class ExpandAbbreviationsDecorator extends TextDecorator {

    public ExpandAbbreviationsDecorator(TextTransform textTransform) {
        super(textTransform);
    }

    @Override
    public String transform(String text) {
        text = textTransform.transform(text);

        text = text.replaceAll("(?U)\\bprof\\.(?!\\w)", "profesor");
        text = text.replaceAll("(?U)\\bProf\\.(?!\\w)", "Profesor");
        text = text.replaceAll("(?U)\\bPROF\\.(?!\\w)", "PROFESOR");

        text = text.replaceAll("(?U)\\bdr\\b", "doktor");
        text = text.replaceAll("(?U)\\bDr\\b", "Doktor");
        text = text.replaceAll("(?U)\\bDR\\b", "DOKTOR");

        text = text.replaceAll("(?U)\\bnp\\.(?!\\w)", "na przykład");
        text = text.replaceAll("(?U)\\bNp\\.(?!\\w)", "Na przykład");
        text = text.replaceAll("(?U)\\bNP\\.(?!\\w)", "NA PRZYKŁAD");

        text = text.replaceAll("(?U)\\bitp\\.(?!\\w)", "i tym podobne");
        text = text.replaceAll("(?U)\\bItp\\.(?!\\w)", "I tym podobne");
        text = text.replaceAll("(?U)\\bITP\\.(?!\\w)", "I TYM PODOBNE");

        return text;
    }
}