
## Wzorzec Dekorator

Każdy dekorator implementuje interfejs `TextTransform` i dodaje własną operację, np.  dopisywanie ` abba`.

`BasicTextTransform` jest podstawowym obiektem, który nie zmienia tekstu. `TextDecorator` jest klasą bazową dla dekoratorów i przechowuje obiekt, na którym wykonywana jest wcześniejsza transformacja. `TextTransformer` tworzy łańcuch dekoratorów na podstawie przekazanych nazw transformacji.

### Przykład działania

Dla transformacji `TEST` i tekstu:

```text
Ala ma kota
```

Wynik:

```text
Ala ma kota abba
```

### Dodatkowe informacje

Jako template do kolejnych dekoratorów można wykorzystać `TestDecorator`

`text = textTransform.transform(text);` --> należy pamiętać o tej linijce na początku każdej nowej transformacji ponieważ wywołuje poprzednią transformację. Bez niej transformacje bedą się nadpisywać zamiast wykonywać w łańcuchu.

## Konwersja liczb całkowitych

`IntegersToWordsDecorator` zamienia liczby od -1000 do 1000 na polskie słowa. Ułamki i liczby poza zakresem pozostają bez zmian.

### Przykład działania

Dla transformacji `INTEGERS_TO_WORDS`:

```text
Ala ma 23 koty.
```

Wynik:

```text
Ala ma dwadzieścia trzy koty.
```

### Testy

Klasa `IntegersToWordsTest` w pliku `TestTransformer.java` sprawdza liczby dodatnie, ujemne, granice zakresu, ułamki i liczby w tekście. Wypisuje `OK` lub `BŁĄD`.

| Wejście | Oczekiwany wynik | Otrzymany wynik | Stan |
| --- | --- | --- | --- |
| 0, 10, 41, 50 | zero, dziesięć, czterdzieści jeden, pięćdziesiąt | zero, dziesięć, czterdzieści jeden, pięćdziesiąt | OK |
| 100, 101, 110, 123 | sto, sto jeden, sto dziesięć, sto dwadzieścia trzy | sto, sto jeden, sto dziesięć, sto dwadzieścia trzy | OK |
| 999, 1000, -123, -1000 | dziewięćset dziewięćdziesiąt dziewięć, tysiąc, minus sto dwadzieścia trzy, minus tysiąc | dziewięćset dziewięćdziesiąt dziewięć, tysiąc, minus sto dwadzieścia trzy, minus tysiąc | OK |
| 1001 -1001 3.14 -2,5 abc123 | 1001 -1001 3.14 -2,5 abc123 | 1001 -1001 3.14 -2,5 abc123 | OK |
| Kot Ali ma 9 żyć a jej pies 99 miesięcy. | Kot Ali ma dziewięć żyć a jej pies dziewięćdziesiąt dziewięć miesięcy. | Kot Ali ma dziewięć żyć a jej pies dziewięćdziesiąt dziewięć miesięcy. | OK |

## Konwersja liczb zmiennoprzecinkowych

`FloatsToWordsDecorator` dziedziczy po `IntegersToWordsDecorator` i wykorzystuje jego regex oraz metodę `toWords`. Zamienia liczby z jedną lub dwiema cyframi po kropce lub przecinku na polskie słowa.

### Przykład działania

Dla transformacji `FLOATS_TO_WORDS`:

```text
Mam 1.5 litra wody.
```

Wynik:

```text
Mam jeden i pięć dziesiątych litra wody.
```

### Testy

Klasa `FloatsToWordsTest` sprawdza niektóre przypadki. Wypisuje `OK` lub `BŁĄD`.

| Wejście | Oczekiwany wynik | Otrzymany wynik | Stan |
| --- | --- | --- | --- |
| 1.5, 2,05, -0.25 | jeden i pięć dziesiątych, dwa i pięć setnych, minus dwadzieścia pięć setnych | jeden i pięć dziesiątych, dwa i pięć setnych, minus dwadzieścia pięć setnych | OK |
| 1.01; 1.02; 3.14; 123; 1.234; 1001.25 | jeden i jedna setna; jeden i dwie setne; trzy i czternaście setnych; 123; 1.234; 1001.25 | jeden i jedna setna; jeden i dwie setne; trzy i czternaście setnych; 123; 1.234; 1001.25 | OK |

## Rozwijanie skrótów

`ExpandAbbreviationsDecorator` zamienia wybrane skróty
na ich pełne odpowiedniki z zachowaniem wielkości liter.

Obsługiwane skróty:

| Skrót | Pełna postać |
| --- | --- |
| prof. | profesor |
| dr | doktor |
| np. | na przykład |
| itp. | i tym podobne |

### Przykład działania

Dla transformacji `EXPAND_ABBREVIATIONS`:

```text
Pan Prof. spóźnił się na zajęcia
```

Wynik:

```text
Pan Profesor spóźnił się na zajęcia
```

### Testy

Klasa `ExpandAbbreviationsTest` w pliku `TestTransformer.java`
sprawdza rozwijanie skrótów, zachowanie wielkości liter
oraz pozostawienie pozostałych wyrazów bez zmian.
Wypisuje `OK` lub `BŁĄD`.

## Zwijanie w skróty

`ShortenAbbreviationsDecorator` zamienia pełne postacie
wybranych wyrażeń na skróty z zachowaniem wielkości liter.

### Przykład działania

Dla transformacji `SHORTEN_ABBREVIATIONS`:

```text
Pan Profesor spóźnił się na zajęcia
```

Wynik:

```text
Pan Prof. spóźnił się na zajęcia
```

## Konwersja znaków specjalnych na format LaTeX

`LatexSpecialCharactersDecorator` zamienia wybrane znaki specjalne
na format wspierany przez LaTeX poprzez dodanie przed nimi
odwrotnego ukośnika. Pozostałe znaki pozostają bez zmian.

Obsługiwane znaki:

| Znak | Postać LaTeX |
| --- | --- |
| `&` | `\&` |
| `$` | `\$` |

### Przykład działania

Dla transformacji `LATEX_SPECIAL_CHARACTERS`:

```text
John Smith & Sons
```

Wynik:

```text
John Smith \& Sons
```

### Testy

Klasa `LatexSpecialCharactersTest` w pliku `TestTransformer.java`
sprawdza zamianę pojedynczych znaków specjalnych, występowanie
wielu znaków specjalnych w tekście, pozostawienie pozostałych
znaków bez zmian oraz obsługę pustego tekstu.
Wypisuje `OK` lub `BŁĄD`.

| Wejście | Oczekiwany wynik |
| --- | --- |
| `&` | `\&` |
| `$` | `\$` |
| `John Smith & Sons` | `John Smith \& Sons` |
| `Price: $100` | `Price: \$100` |
| `$10 & $20` | `\$10 \& \$20` |
| `&&$$` | `\&\&\$\$` |
| `Ala ma kota` | `Ala ma kota` |
| `100% #test` | `100% #test` |
| Pusty tekst | Pusty tekst |

## Usuwanie powtarzających się wyrazów

Transformacja `REMOVE_DUPLICATES` usuwa identyczne wyrazy występujące bezpośrednio obok siebie, pozostawiając tylko ich pierwsze wystąpienie.

### Testy

Testy znajdują się w klasie `RemoveDuplicatesTest` w pliku `TestTransformer.java`.

| Tekst wejściowy | Oczekiwany wynik |
|---|---|
| do do | do |
| do do do do | do |
| do do po po | do po |
| żółć żółć 你好 你好 | żółć 你好 |

Testy można uruchomić za pomocą metody `main()` klasy `TestTransformer`.

## Zmiana wielkości liter

Transformacja `UpperDecorator` zamienia wszystkie litery na wielkie, `LowerDecorator` zamienia wszystkie litery na małe, a `CapitalizeDecorator` zamienia pierwszą literę każdego wyrazu na wielką. 
Oryginalne spacje, tabulatory oraz znaki nowej linii pozostają bez zmian.

### Dostępne transformacje

| Transformacja | Działanie |
| --- | --- |
| `UPPERCASE` | Zamiana wszystkich liter na wielkie |
| `LOWERCASE` | Zamiana wszystkich liter na małe |
| `CAPITALIZE` | Zamiana pierwszej litery każdego wyrazu na wielką |

### Przykład działania

Dla tekstu:

```text
hello world
```

Wyniki transformacji:

| Transformacja | Wynik |
| --- | --- |
| `UPPERCASE` | `HELLO WORLD` |
| `LOWERCASE` | `hello world` |
| `CAPITALIZE` | `Hello World` |

### Testy

Klasy `UpperTest`, `LowerTest` oraz `CapitalizeTest` w pliku `TestTransformer.java` sprawdzają poprawność działania poszczególnych transformacji, obsługę pustego tekstu oraz zachowanie spacji, tabulatorów i znaków nowej linii. Testy wypisują `OK` lub `BŁĄD`.

**Przykładowe przypadki testowe:**

| Transformacja | Wejście | Oczekiwany wynik |
| --- | --- | --- |
| `UPPER` | `hello world` | `HELLO WORLD` |
| `UPPER` | `hello\tworld` | `HELLO\tWORLD` |
| `UPPER` | `hello\nworld` | `HELLO\nWORLD` |
| `LOWER` | `HELLO WORLD` | `hello world` |
| `LOWER` | `HELLO\tWORLD` | `hello\tworld` |
| `LOWER` | `HELLO\nWORLD` | `hello\nworld` |
| `CAPITALIZE` | `hello world` | `Hello World` |
| `CAPITALIZE` | `  hello    world` | `  Hello    World` |
| `CAPITALIZE` | `hello\tworld` | `Hello\tWorld` |
| `CAPITALIZE` | `hello\nworld` | `Hello\nWorld` |
| `CAPITALIZE` | Pusty tekst | Pusty tekst |

## Odwracanie tekstu z zachowaniem pozycji wielkich i małych liter

`ReverseDecorator` odwraca kolejność znaków w tekście, zachowując pozycje wielkich i małych liter względem oryginalnego ciągu znaków. Oznacza to, że po odwróceniu tekstu wielkie litery znajdują się na tych samych pozycjach, na których występowały przed transformacją. Pozostałe litery są zamieniane na małe.

Transformacja obsługuje pełne punkty kodowe Unicode, w tym znaki spoza podstawowej płaszczyzny Unicode.

### Przykład działania

Dla transformacji `REVERSE`:

```text
MirEk
```

Wynik:

```text
KerIm
```

### Testy

Klasa `ReverseTest` w pliku `TestTransformer.java` sprawdza odwracanie ciągu znaków, zachowanie pozycji wielkich i małych liter, obsługę znaków Unicode oraz pustego tekstu. Testy wypisują `OK` lub `BŁĄD`.

| Wejście | Oczekiwany wynik |
| --- | --- |
| `MirEk` | `KerIm` |
| `Hello` | `Olleh` |
| `ABC` | `CBA` |
| `abc` | `cba` |
| `Ala ma kota` | `Atok am ala` |
| Pusty tekst | Pusty tekst |


## REST API

Program obsługuje żądania HTTP poprzez REST API oraz Spring Boot'a, dzięki czemu możliwa jest komunikacja z działającym, lokalnie hostowanym, serwerem aplikacji.
Program wykorzystuje poniższe struktury do obsługi żądań i odpowiedzi HTTP.

### Struktura Żądań

Struktura żądań znajduje się w `TransformRequest` i składa się z pola `text` typu String, który stanowi tekst, który ma zostać poddany transformacjom, a także z pola `transforms` typu String List, który przechowuje transformacje i ich kolejność wykonania.

**Struktura w formacie JSON:**
```json
{
  "text" : "",
  "transforms": []
}
```

### Struktura Odpowiedzi

Struktura odpowiedzi znajduje się w `TransformResponse` i składa się z pola `result` typu String, który przechowuje tekst z żądania poddany transformacjom zawartym w żądaniu.

**Struktura w formacie JSON:**
```json
{
  "result": ""
}
```

### Metody Komunikacji HTTP

Program obsługuje metody `GET` i `POST`. `GET` wykorzystuje adres URL do przekazywania wartości. `POST` wykorzystuje strukturę JSON do przekazywania wartości w ciele żądania.

**Struktura GET:**
```http request
GET http://localhost:8080/""?transforms=""&transforms=""...
```

**Struktura POST:**
```json
{
  "text" : "",
  "transforms" : []
}
```

### Testy

**POST:**

| Tekst wejściowy | Oczekiwany wynik |
|---|---|
| `"text" : "Ala ma 23 koty, "transforms" : ["INTEGERS_TO_WORDS","TEST"]` | `"result" : "Ala ma dwadzieścia trzy koty abba"`|
| `"text" : "Ala ma 23 koty, "transforms" : ["ERROR"]` | `"error": "Bad Request", "message": "Nieznana transformacja ERROR", "status": 400` |

**GET:**

| Tekst wejściowy | Oczekiwany wynik |
|---|---|
| `http://localhost:8080/api/transform?text=Ala%20ma%2023%20koty&transforms=INTEGERS_TO_WORDS`| `"result" : "Ala ma dwadzieścia trzy koty"` |
|`http://localhost:8080/api/transform?text=Ala%20ma%2023%20koty&transforms=ERROR`|`"error": "Bad Request", "message": "Nieznana transformacja ERROR", "status": 400` |


### Zabezpieczenie przed SQL Injection oraz Code Injection

Klasa `InjectionFilter` odpowiada za wykrywanie potencjalnych prób SQL Injection oraz Code Injection w tekście wejściowym przekazywanym za pomocą żądań `GET` oraz `POST`.

Weryfikacja tekstu wykonywana jest automatycznie przed rozpoczęciem transformacji za pomocą metody `validate()`. Do wykrywania potencjalnych zagrożeń wykorzystywane są wyrażenia regularne.

**Dostępne metody:**

| Metoda | Działanie |
| --- | --- |
| `containsSqlInjection()` | Wykrywanie wybranych konstrukcji składni SQL |
| `containsCodeInjection()` | Wykrywanie wybranych konstrukcji składni Java, PHP, JavaScript oraz HTML |
| `validate()` | Weryfikacja tekstu wejściowego oraz zgłaszanie wyjątku w przypadku wykrycia zagrożenia |

W przypadku wykrycia potencjalnego zagrożenia zgłaszany jest wyjątek `IllegalArgumentException`, obsługiwany przez klasę `RestExceptionHandler`. Przetwarzanie żądania zostaje przerwane, a serwer zwraca odpowiedź HTTP 400 Bad Request.

#### Przykład działania

**Żądanie POST:**

```json
{
  "text": "SELECT * FROM users",
  "transforms": ["UPPERCASE"]
}
```

**Oczekiwana odpowiedź:**

```json
{
  "error": "Bad Request",
  "message": "Wykryto potencjalną próbę SQL Injection.",
  "status": 400
}
```

#### Testy

Klasa `InjectionFilterTest` sprawdza poprawność wykrywania potencjalnych prób SQL Injection oraz Code Injection, obsługę wartości null oraz poprawność weryfikacji tekstu niezawierającego zagrożeń.

| Tekst wejściowy | Oczekiwany wynik |
| --- | --- |
| `SELECT * FROM users` | Wykryto SQL Injection |
| `DROP TABLE users` | Wykryto SQL Injection |
| `sElEcT * FrOm users` | Wykryto SQL Injection |
| `System.out.println("Test");` | Wykryto Code Injection |
| `console.log('Test');` | Wykryto Code Injection |
| `<?php echo 'Test'; ?>` | Wykryto Code Injection |
| `<h1>Test</h1>` | Wykryto Code Injection |
| `<script>alert('Test')</script>` | Wykryto Code Injection |
| `Ala ma kota` | Brak wykrytego zagrożenia |
| `Zażółć gęślą jaźń` | Brak wykrytego zagrożenia |
| `O'Connor` | Brak wykrytego zagrożenia |
| `2 < 5` | Brak wykrytego zagrożenia |
| `null` | IllegalArgumentException |

Testy jednostkowe można uruchomić za pomocą polecenia `mvn test`.

///////////////////////////////////////
### Zabezpieczenie przed SQL Injection oraz Code Injection

Klasa `InjectionFilter` odpowiada za wykrywanie potencjalnych prób SQL Injection oraz Code Injection w tekście wejściowym przekazywanym za pomocą żądań `GET` oraz `POST`.
Weryfikacja tekstu wykonywana jest automatycznie przed rozpoczęciem transformacji za pomocą metody `validate()`. Do wykrywania potencjalnych zagrożeń wykorzystywane są wyrażenia regularne.

**Dostępne metody:**

| Metoda | Działanie |
| --- | --- |
| `containsSqlInjection()` | Wykrywanie wybranych konstrukcji składni SQL |
| `containsCodeInjection()` | Wykrywanie wybranych konstrukcji składni Java, PHP, JavaScript oraz HTML |
| `validate()` | Weryfikacja tekstu wejściowego oraz zgłaszanie wyjątku w przypadku wykrycia zagrożenia |

W przypadku wykrycia potencjalnego zagrożenia zgłaszany jest wyjątek `IllegalArgumentException`, obsługiwany przez klasę `RestExceptionHandler`. Przetwarzanie żądania zostaje przerwane, a serwer zwraca odpowiedź HTTP 400 Bad Request.

#### Przykład działania

**Żądanie POST:**

```json
{
  "text": "SELECT * FROM users",
  "transforms": ["UPPERCASE"]
}
```

**Oczekiwana odpowiedź:**

```json
{
  "error": "Bad Request",
  "message": "Wykryto potencjalną próbę SQL Injection.",
  "status": 400
}
```

#### Testy

Klasa `InjectionFilterTest` sprawdza poprawność wykrywania potencjalnych prób SQL Injection oraz Code Injection, obsługę wartości null oraz poprawność weryfikacji tekstu niezawierającego zagrożeń.

| Tekst wejściowy | Oczekiwany wynik |
| --- | --- |
| `SELECT * FROM users` | Wykryto SQL Injection |
| `DROP TABLE users` | Wykryto SQL Injection |
| `sElEcT * FrOm users` | Wykryto SQL Injection |
| `System.out.println("Test");` | Wykryto Code Injection |
| `console.log('Test');` | Wykryto Code Injection |
| `<?php echo 'Test'; ?>` | Wykryto Code Injection |
| `<h1>Test</h1>` | Wykryto Code Injection |
| `<script>alert('Test')</script>` | Wykryto Code Injection |
| `Ala ma kota` | Brak wykrytego zagrożenia |
| `Zażółć gęślą jaźń` | Brak wykrytego zagrożenia |
| `O'Connor` | Brak wykrytego zagrożenia |
| `2 < 5` | Brak wykrytego zagrożenia |
| `null` | IllegalArgumentException |

Uruchomienie testów jednostkowych - `mvn test`.