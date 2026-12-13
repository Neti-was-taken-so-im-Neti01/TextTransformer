
package pl.put.poznan.transformer.rest;

/**
 * Klasa stanowiąca strukturę obiektową żądań HTTP odbieranych przez REST API. Struktura składa się
 * z tekstu, który ma zostać poddany transformacjom, a także z  listy.
 * transformacji, które mają zostać wykonane.
 */

public class TransformRequest {

    private String text;
    private String[] transforms;

    public TransformRequest() {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String[] getTransforms() {
        return transforms;
    }

    public void setTransforms(String[] transforms) {
        this.transforms = transforms;
    }
}
