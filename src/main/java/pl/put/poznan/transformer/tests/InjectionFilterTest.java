package pl.put.poznan.transformer.tests;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.rest.InjectionFilter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testy jednostkowe klasy InjectionFilter.
 */
class InjectionFilterTest {

    @Test
    void shouldDetectSqlSelect() {
        assertTrue(
                InjectionFilter.containsSqlInjection(
                        "SELECT * FROM users"
                )
        );
    }

    @Test
    void shouldDetectSqlDropTable() {
        assertTrue(
                InjectionFilter.containsSqlInjection(
                        "DROP TABLE users"
                )
        );
    }

    @Test
    void shouldDetectSqlRegardlessOfLetterCase() {
        assertTrue(
                InjectionFilter.containsSqlInjection(
                        "sElEcT * FrOm users"
                )
        );
    }

    @Test
    void shouldDetectJavaCode() {
        assertTrue(
                InjectionFilter.containsCodeInjection(
                        "System.out.println(\"Test\");"
                )
        );
    }

    @Test
    void shouldDetectJavaScriptCode() {
        assertTrue(
                InjectionFilter.containsCodeInjection(
                        "console.log('Test');"
                )
        );
    }

    @Test
    void shouldDetectPhpCode() {
        assertTrue(
                InjectionFilter.containsCodeInjection(
                        "<?php echo 'Test'; ?>"
                )
        );
    }

    @Test
    void shouldDetectHtmlCode() {
        assertTrue(
                InjectionFilter.containsCodeInjection(
                        "<h1>Test</h1>"
                )
        );
    }

    @Test
    void shouldAcceptNormalText() {
        assertDoesNotThrow(
                () -> InjectionFilter.validate("Ala ma kota")
        );
    }

    @Test
    void shouldAcceptPolishCharacters() {
        assertDoesNotThrow(
                () -> InjectionFilter.validate("Zażółć gęślą jaźń")
        );
    }

    @Test
    void shouldAcceptApostrophe() {
        assertDoesNotThrow(
                () -> InjectionFilter.validate("O'Connor")
        );
    }

    @Test
    void shouldAcceptMathematicalExpression() {
        assertDoesNotThrow(
                () -> InjectionFilter.validate("2 < 5")
        );
    }

    @Test
    void shouldRejectSqlInjection() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InjectionFilter.validate("DROP TABLE users")
        );
    }

    @Test
    void shouldRejectCodeInjection() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InjectionFilter.validate("<script>alert('Test')</script>")
        );
    }

    @Test
    void shouldRejectNullText() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InjectionFilter.validate(null)
        );
    }
}