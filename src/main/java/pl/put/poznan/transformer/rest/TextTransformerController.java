
package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pl.put.poznan.transformer.logic.TextTransformer;

import java.util.Arrays;


/**
 * Klasa odpowiedzialna za implementację REST API i komunikację z klientem za pośrednictwem komunikatów
 * HTTP. Obsługiwane są dwie metody: POST i GET
 */

@RestController
@RequestMapping("/api/transform")
public class TextTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(TextTransformerController.class);

    /**
     * Implementacja metody POST
     * Przyjmuje tekst oraz listę transformacji w formacie JSON
     * Tworzy nowy obiekt TextTransformer i przekazuje do niego dane
     * Przy braku tekstu wejściowego zwraca błąd IllegalArgumentException
     * Weryfikuje tekst wejściowy pod kątem SQL Injection oraz Code Injection.
     * @param request dane wejściowe transformacji
     * @return odpowiedź z przekształconym tekstem
     * @throws IllegalArgumentException w przypadku braku tekstu
     * lub wykrycia potencjalnego zagrożenia
     */
    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<TransformResponse> post(
            @RequestBody TransformRequest request) {

        String text = request.getText();
        String[] transforms = request.getTransforms();

        InjectionFilter.validate(text);

        logger.debug("Tekst wejściowy: {}", text);
        logger.debug("Transformacje: {}", Arrays.toString(transforms));

        if (text == null) {
            throw new IllegalArgumentException("Tekst wejściowy nie może być pusty.");
        }

        TextTransformer transformer = new TextTransformer(transforms);

        String result = transformer.transform(text);

        return ResponseEntity.ok(new TransformResponse(result));
    }

    /**
     * Implementacja metody GET.
     * Przyjmuje tekst i transformacje jako parametry URL.
     * Tworzy nowy obiekt TextTransformer i przekazuje do niego dane.
     * Weryfikuje tekst wejściowy pod kątem SQL Injection oraz Code Injection.
     * @param text tekst wejściowy
     * @param transforms nazwy transformacji
     * @return odpowiedź z przekształconym tekstem
     * @throws IllegalArgumentException w przypadku braku tekstu
     * lub wykrycia potencjalnego zagrożenia
     */
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TransformResponse> get(
            @RequestParam String text,
            @RequestParam(required = false) String[] transforms) {

        InjectionFilter.validate(text);

        logger.debug("Tekst wejściowy: {}", text);
        logger.debug("Transformacje: {}", Arrays.toString(transforms));

        TextTransformer transformer = new TextTransformer(transforms);

        String result = transformer.transform(text);

        return ResponseEntity.ok(new TransformResponse(result));
    }
}
