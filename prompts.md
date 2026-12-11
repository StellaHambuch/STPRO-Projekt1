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

> Ich will heute mein Projekt in STPRO fertig machen. Schau bitte in Moodle unter dem Fach nach, welche Punkte erfüllt sein müssen und welche To-dos ich heute habe. Wir machen ja eh Agentic Programming, da bist du auch der Programmierer.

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

---

## 11.12.2026 (3)

**Prompt:**

> Kannst du noch mein Prompt-Protokoll und die README abgleichen, ob dann alles in allem alles passt, sodass ich wirklich nur noch testen bzw. das Video machen muss?

**Ergebnis:**

- `README.md` vom geplanten auf den fertigen Stand gebracht (Abschnitte „Funktionen“ und „Aufbau“ statt „Geplante Nutzung“).
- `features.md`, `manual.md` und dieses Protokoll mit dem Code abgeglichen; Schlusssatz in `features.md` und die Startanleitung in `manual.md` aktualisiert.
- Abgabe-Anforderungen aus Moodle geprüft: mindestens 5 Features fertig und abgehakt, Code kompiliert.

---

## 11.12.2026 (4) – nachträgliche Erweiterung

*Zusätzliche Änderung, die nicht in der ursprünglichen Featureliste (1–17) geplant war. Sie wurde nach Fertigstellung aller geplanten Features auf eigenen Wunsch ergänzt.*

**Prompt:**

> Ich hätte gerne noch einen Vorschlag zwecks Budget, das bezieht sich ja auf keine der Kategorien. Kannst du das noch implementieren, dass man das noch festlegen kann pro Kategorie?

**Ergebnis:**

- Neues, zusätzliches Feature 18 (in `features.md` als Erweiterung gekennzeichnet): Array `kategorieBudgets` (gleicher Index wie `kategorien`); Menüpunkt 7 heißt jetzt „Budget festlegen“ und bietet Gesamtbudget oder Budget pro Kategorie an, mit Hinweis, wenn die Kategorie-Budgets zusammen das Gesamtbudget übersteigen.
- Menüpunkt 8 zeigt jetzt Gesamtbudget und jede Kategorie mit Budget getrennt an; die Ausgabe einer Budgetzeile steckt in der neuen Methode `zeigeBudgetZeile`, damit sie nicht doppelt programmiert ist.
- Kompiliert und getestet (Budget setzen, überschreiten, wieder entfernen); `features.md`, `manual.md` und `README.md` ergänzt.

---

## 11.12.2026 (5) – nachträgliche Erweiterung

*Zusätzliche Änderung, die nicht in der ursprünglichen Featureliste (1–17) geplant war. Sie wurde nach Fertigstellung aller geplanten Features auf eigenen Wunsch ergänzt.*

**Prompt:**

> Bei der Ausgabenzusammenfassung fände ich es auch schön, wenn dabei steht: Budget festgelegt ja/nein und wenn ja, wie viel. Dann eine Warnung beim Eintragen, dass es das Budget überschreitet und um wie viel, aber man kann es trotzdem eintragen. Und dann auch bei der Zusammenfassung ein extra Hinweis „Budget um … € überschritten“. Genauso bei Prompt-Protokoll und README ergänzen.

**Ergebnis:**

- Neues, zusätzliches Feature 19: „Ausgaben pro Kategorie“ (Menü 6) zeigt pro Kategorie und für die Gesamtsumme die Budget-Spalte (`Budget: nein` oder Betrag) und rot, um wie viel ein Budget überschritten ist; neue Hilfsmethode `budgetText`.
- Neue Methode `warneBeiBudgetUeberschreitung`: Nach dem Speichern einer Ausgabe wird für deren Monat das Kategorie- und das Gesamtbudget geprüft; bei Überschreitung erscheint eine rote Warnung mit Betrag, die Ausgabe bleibt gespeichert.
- Kompiliert und getestet (Budget unterschritten, Kategorie- und Gesamtbudget überschritten); `features.md` (unter „Nachträgliche Erweiterung“), `README.md` und `manual.md` ergänzt.

---

## 11.12.2026 (6) – nachträgliche Änderung

*Optische Anpassung nach Fertigstellung, auf eigenen Wunsch.*

**Prompt:**

> Beim Budgetverbrauch gefallen mir die ### nicht, kann man das noch wegmachen? Auch dokumentieren bitte beim Prompt-Protokoll.

**Ergebnis:**

- In `zeigeBudgetZeile` die Zeile mit dem `#`-Fortschrittsbalken entfernt: Menü 8 „Budgetverbrauch“ zeigt jetzt nur noch Budget, Ausgegeben mit Prozent und Rest bzw. Überschreitung.
- Die Balken bei „Ausgaben pro Kategorie“ (Feature 9) und beim Sparfortschritt (Feature 16) bleiben unverändert, die Featureliste stimmt also weiterhin.
- Kompiliert und getestet; Beispiel in `manual.md` angepasst.
