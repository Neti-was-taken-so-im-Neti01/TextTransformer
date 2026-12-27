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

## Reguły Opisywania Zmian

Każda zmiana dokonana w projekcie musi być jasno opisana, tak aby weryfikując je można było jednoznacznie określić co zostało zmienione bez dogłębnego sprawdzania kodu zmian.

**Commity**

Commity powinny być deskryptywne, zarówno ich tytuły jak i treść komentarza.<br>

*Tytuł* powinien zawierać główną dokonaną zmianę. Jeśli w ramach commita dokonano więcej niż jedną zmianę to tytuł powinien wskazywać na grupę zmian, jeśli da się je pogrupować. W ostateczności tytuł może być ogólny lub wskazywać na arbitralnie wybraną, największą zmianę. Zabronione jest tworzenie tytułów, które opisują zmiany, które nie zostały dokonane, albo które nie są deskryptywne (jak np.: "Szybka Poprawka"). Commity, które dodają plik .jar i zmieniają wersję na kolejną wersję stabilną mają w tytule zawierać: [Wersja Stabilna]<br>

*Komentarz* powinien precyzyjniej opisywać zmiany dokonane, wypisując je po kolei. Preferowana jest forma bezosobowa (czyli np.: "Dodano" zamiast "Dodałem"). Zalecany schemat to:
- Dodano - jeśli dodana została jakaś nowa funkcjonalność, nowy plik lub nowa metoda
- Zmieniono - jeśli zmieniona została jakaś funkcjonalność, plik lub metoda
- Usunięto - jeśli usunięta została jakaś funkcjonalność, plik lub metoda
Dopuszczalne są również inne formy prezentacji zmian jeśli któraś z powyższych jest zbyt ograniczająca lub nie przedstawia wyraźnie zmian, które mają zostać opisane.

**Przykład**
```md
*Integracja REST API [Wersja Stabilna]*

Dodano pełną itegrację REST API do TextTransformerController
Dodano obsługę błędów
Zmieniono README.md
Zmieniono wersję na 2.0
Usunięto poprzednią metodę inicjalizującą program
Utworzono nowy plik .jar
```

**Pull Requesty**

Tak samo jak commity, PRy również mają być deskryptywne. 

*Tytuł* powinien być podobny lub taki sam jak tytuł Issue, który ma zostać zamknięty. Jeśli zamykane jest więcej niż jedno Issue dopuszczalne jest zastosowanie własnego tytułu, preferowalnie łączącego tytuły wszystkich zamykanych Issue.<br>

*Opis* powinien zawierać wszystkie dokonane zmiany. Zalecanym podejściem jest skopiowanie zawartości wszystkich commitów, które były składową łączonego Brancha, za wyjątkiem oczywiście nieaktualnych wpisów (np.: "Dodano plik test.java" i potem "Usunięto plik test.java" nie jest wymagane zawarcie tych wpisów)<br>

*Zatwierdzanie* PRa musi posiadać komentarz, który wskazuje, że osoba zatwierdzająca zweryfikowała zmiany i potwierdza prawidłowe działanie. Istotne jest to aby PRy były weryfikowane po to aby uniknąć tworzenia kolejnych zmian, które mają poprawiać zmiany zaakceptowane i wrzucone na Main. Z tego też powodu osoba akceptująca bierze odpowiedzialność za poprawne działanie programu po zmianie. Komentarz zatwierdzania przez to stanowi potwierdzenie, że osoba zatwierdzająca zweryfikowała zmiany. Zalecane jest opisanie krótko procesu weryfikacji oraz ich wyników, szczególnie czy są zgodne z testami.

**Przykład Zatwierdzenia**

```md
Projekt buduje się poprawnie
Kod poprawny
Metody wywoływane są poprawnie
Testy zwracają poprawne wyniki
```
