
package pl.put.poznan.transformer.logic;

/**
 * Klasa odpowiedzialna za wykonywanie transformacji tekstu
 * z wykorzystaniem wzorca projektowego Dekorator.
 *
 * Tworzy łańcuch dekoratorów na podstawie przekazanych
 * nazw transformacji i wykonuje go na podanym tekście.
 *
 * @see TextTransform
 * @see TextDecorator
 */
public class TextTransformer {

    private final String[] transforms;

    /**
     * Tworzy obiekt transformatora tekstu.
     *
     * @param transforms tablica nazw transformacji do wykonania
     */
    public TextTransformer(String[] transforms){
        this.transforms = transforms;
    }

    /**
     * Wykonuje wskazane transformacje na przekazanym tekście
     * w kolejności ich występowania w tablicy transformacji.
     *
     * @param text tekst przeznaczony do transformacji
     * @return tekst po wykonaniu wszystkich transformacji
     * @throws IllegalArgumentException gdy podano nieznaną transformację
     */
    public String transform(String text){

        //Podstawowy obiekt nie zmieniający tekstu
        TextTransform result = new BasicTextTransform();

        if (transforms != null){
            for (String transform : transforms) {
                //Zmiana na wielkie litery zeby ujednolicic styl nazw transformacji
                switch (transform.toUpperCase()){
                    case "TEST":
                        result = new TestDecorator(result);
                        break;

                    case "INTEGERS_TO_WORDS":
                        result = new IntegersToWordsDecorator(result);
                        break;

                    case "FLOATS_TO_WORDS":
                        result = new FloatsToWordsDecorator(result);
                        break;

                    case "EXPAND_ABBREVIATIONS":
                        result = new ExpandAbbreviationsDecorator(result);
                        break;

                    case "SHORTEN_ABBREVIATIONS":
                        result = new ShortenAbbreviationsDecorator(result);
                        break;

                    case "LATEX_SPECIAL_CHARACTERS":
                        result = new LatexSpecialCharactersDecorator(result);
                        break;
                    
                    case "UPPERCASE":
                        result = new UpperDecorator(result);
                        break;
                
                    case "LOWERCASE":
                        result = new LowerDecorator(result);
                        break;

                    case "CAPITALIZE":
                        result = new CapitalizeDecorator(result);
                        break;

                    case "REMOVE_DUPLICATES":
                        result = new RemoveDuplicatesDecorator(result);
                        break;

                    case "REVERSE":
                        result = new ReverseDecorator(result);
                        break;

                    case "SORT_WORDS":
                        result = new SortWordsDecorator(result);
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Nieznana transformacja " + transform
                        );
                }
            }
        }
        return result.transform(text);
    }
}


