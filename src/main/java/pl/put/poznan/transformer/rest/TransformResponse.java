
package pl.put.poznan.transformer.rest;

/**
 * Klasa stanowiąca strukturę odpowiedzi HTTP wysyłanej przez REST API. Składa się ona wyłącznie z rezultatu
 * transformacji wykonanych na podanym w żądaniu tekście.
 */

public class TransformResponse {

    private String result;

    public TransformResponse() {
    }

    public TransformResponse(String result) {
        this.result = result;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
