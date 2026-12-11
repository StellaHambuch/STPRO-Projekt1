# Prompt-Protokoll

Hier wird festgehalten, mit welchen Prompts die KI am Projekt gearbeitet hat und was dabei geändert wurde.

---

## 10.11.2026

**Prompt:**

> Lies readme.md, features.md und agents.md in diesem Ordner.
>
> Erstelle die erste Basisversion meines Java-Konsolenprogramms "Money Manager":
>
> 1. Schreibe den Grundaufbau (Main-Klasse mit Konsolenmenü, Eingabe über Scanner).
> 2. Implementiere genau EIN Feature aus features.md vollständig – nimm das
>    einfachste bzw. das erste in der Liste. Die anderen Features nur als
>    Menüpunkt mit "noch nicht implementiert".
> 3. Halte den Code einfach: strukturierte Programmierung, nur Methoden,
>    Variablen, if/else, Schleifen, Arrays oder ArrayList. Keine Frameworks,
>    keine externen Libraries, keine fortgeschrittenen Konzepte.
> 4. Kompiliere den Code mit javac und behebe alle Fehler, bis er fehlerfrei
>    kompiliert. Starte das Programm einmal testweise.
> 5. Erstelle manual.md: wie man das Programm kompiliert, startet und bedient
>    (jede Menüoption mit Beispiel-Eingabe).
> 6. Setze in features.md beim implementierten Feature ein Häkchen ([x]).
> 7. Kommentiere den Code kurz auf Deutsch, damit ich ihn verstehe und
>    erklären kann.
>
> Erkläre mir am Ende in 5 Sätzen, wie der Code aufgebaut ist und an welcher
> Zeile ein Breakpoint sinnvoll wäre, um das Feature zu debuggen.
>
> 8. Führe ein Prompt-Protokoll: Erstelle die Datei prompts.md (falls sie
>    noch nicht existiert) und füge unten einen neuen Eintrag hinzu mit:
>    - Datum (heute)
>    - meinem Prompt im Wortlaut
>    - 2–3 Stichpunkten, was du daraufhin gemacht bzw. geändert hast
>    Ergänze in readme.md einen kurzen Abschnitt "Vorgehen", der auf
>    prompts.md verweist.

**Ergebnis:**

- `src/MoneyManager.java` (Hauptmenü mit Scanner) und `src/Ausgabe.java` (Record) erstellt; Feature 1 „Ausgabe eintragen“ umgesetzt, inklusive Prüfung der Eingaben und Speicherung in einem Array. Alle anderen Menüpunkte zeigen „noch nicht implementiert“.
- Mit `javac` fehlerfrei kompiliert und einmal mit Testeingaben gestartet.
- `manual.md` und `prompts.md` angelegt, in `features.md` Feature 1 abgehakt (die anderen mit `[ ]` markiert), in `README.md` den Abschnitt „Vorgehen“ ergänzt.

---

## 11.12.2026

**Prompt:**

> Ich will heute mein Projekt fertig machen. Schau in Moodle nach, welche Punkte für die finale Abgabe erfüllt sein müssen, und programmiere die fehlenden Features (mindestens 5 müssen fertig sein). Halte dich an readme.md, features.md und agents.md.

**Ergebnis:**

- Neuer Record `src/Einnahme.java`; in `MoneyManager.java` die Features 2 (Einnahme eintragen), 3 (Alle Buchungen anzeigen), 4 (Nach Kategorie anzeigen), 5 (Symbole pro Kategorie), 7 (Monatsübersicht), 8 (Ausgaben pro Kategorie) und 9 (Textgrafik mit `#`-Balken) umgesetzt. Daten weiterhin nur in Arrays, keine Collections.
- Kleine Hilfsmethoden ergänzt (`istImMonat`, `leseMonat`, `balken`, `formatiereBetrag` u. a.), damit jede Methode nur eine Aufgabe hat.
- Mit `javac` kompiliert und mit Testeingaben inklusive Fehleingaben ausprobiert; `features.md` abgehakt und `manual.md` für alle neuen Menüpunkte ergänzt.

---

## 11.12.2026 (2)

**Prompt:**

> Muss ich nicht alle Features fertig machen? Ein paar wären schon noch cool.

**Ergebnis:**

- Restliche Features umgesetzt: 6 (Kategorien farbig mit ANSI-Codes, abschaltbar über `FARBEN_AN`), 10 und 11 (Monatsbudget und Budgetverbrauch mit Prozent, Balken und Warnung), 12 bis 16 (Sparziele mit neuem Record `src/Sparziel.java`, eigenem Untermenü, Symbolen, Betrag hinzufügen/anpassen und Fortschrittsbalken) sowie 17 (Hauptmenü mit Sparziel-Bereich).
- `leseBetrag` um eine zweite Variante mit eigener Frage erweitert, bei der auch 0 erlaubt ist; Platzhalter „noch nicht implementiert“ entfernt.
- Kompiliert und mit Testeingaben (auch ungültigen) durchgespielt; alle 17 Features in `features.md` abgehakt, `manual.md` ergänzt.
