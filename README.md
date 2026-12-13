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

## System Wersjonowania Projektu

Od commit'a #4e7bba8 projekt TextTransformer poddany zostaje wersjonowaniu za pomocą tag'ów na GitHubie. Wszystkie tag'i podążają poniższą strukturą:

*X.Y*

gdzie:<br>
X - najnowsza stabilna wersja projektu, która buduje się i jest w pełni funkcjonalna<br>
Y - najnowsza nowa funkcjonalność lub poprawka

Zmiany tag'u jak i wersji projektu w `pom.xml` powinny być dokonywane wraz z merge'em branch'a podczas pull request'u. Może to być osobny commit niepowiązany z jakimkolwiek Issue.

## Kompilacja Projektu

Od wersji 1.0 dostępny będzie plik .jar powiązany z ostatnią dostępną wersją np.: `target/io-project-architecture-1.0.jar`. Stworzenie pakietu .jar jest opcjonalne przy wersjach pośrednich, lecz obligatoryjne przy przejściu do następnej wersji stabilnej.

Aby zkompilować program należy zbudować go z pliku .jar poprzez poniższą komendę

```bash
java -jar target/io-project-architecture-X.Y.jar
```
gdzie X.Y to najnowsza dostępna wersja projektu.

## Dokumentacja JavaDoc

Dokumentacja JavaDoc jest generowana automatycznie podczas budowania projektu za pomocą polecenia:

```bash
mvn clean package
```

Wygenerowana dokumentacja znajduje się w katalogu `target/reports/apidocs/`. Aby ją wyświetlić, należy otworzyć plik `index.html` w przeglądarce.

Nowe warianty transformacji tekstu powinny zawierać komentarze JavaDoc. Zostaną one automatycznie uwzględnione podczas kolejnego budowania projektu.