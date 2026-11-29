package pl.put.poznan.transformer.logic;

public class ShortenAbbreviationsDecorator extends TextDecorator {

    public ShortenAbbreviationsDecorator(TextTransform textTransform) {
        super(textTransform);
    }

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