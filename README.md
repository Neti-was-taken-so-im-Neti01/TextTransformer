# TextTransformer

## Sekcja Organizacyjna

**Skład Zespołu:**

164015 - Tomasz Baranowski <br>
164081 - Jakub Wiese <br>
164106 - Filip Woźniak <br>
163994 - Karol Tokarek <br>

**Backlog Sprintu 1**
<br>
https://docs.google.com/spreadsheets/d/1iaAph0RFnFgsYcsHD4KUbHQH0wGnPuSG/edit?usp=sharing&ouid=106266711738993776922&rtpof=true&sd=true

## Opis Projektu

TextTransformer to program napisany w języku Java, który służy do modyfikowania stylu i struktury wprowadzonego tekstu, umożliwiając na odwracanie, kapitalizowanie bądź pomniejszanie tekstu a także na rozwijanie i zwijanie skrótów, jak i zamianę liczb na ich słowny odpowiednik. Program ten wykorzystywać będzie REST API do komunikacji i integracji z innymi narzędziami, będzie miała swoje własne GUI do lokalnego wykorzystania, a swoje działanie opierać będzie o wzorzec projektowy Dekorator wykorzystany do modyfikacji tekstu.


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
