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

> Ich möchte mein Projekt heute fertigstellen. Bitte prüfe im Moodle-Kurs, welche Anforderungen für die finale Abgabe erfüllt sein müssen, und erstelle daraus eine To-do-Liste. Setze anschließend die noch fehlenden Features um.

**Ergebnis:**

- Neuer Record `src/Einnahme.java`; in `MoneyManager.java` die Features 2 (Einnahme eintragen), 3 (Alle Buchungen anzeigen), 4 (Nach Kategorie anzeigen), 5 (Symbole pro Kategorie), 7 (Monatsübersicht), 8 (Ausgaben pro Kategorie) und 9 (Textgrafik mit `#`-Balken) umgesetzt. Daten weiterhin nur in Arrays, keine Collections.
- Kleine Hilfsmethoden ergänzt (`istImMonat`, `leseMonat`, `balken`, `formatiereBetrag` u. a.), damit jede Methode nur eine Aufgabe hat.
- Mit `javac` kompiliert und mit Testeingaben inklusive Fehleingaben ausprobiert; `features.md` abgehakt und `manual.md` für alle neuen Menüpunkte ergänzt.

---

## 11.12.2026 (2)

**Prompt:**

> Setze bitte auch die restlichen Features aus features.md um, damit der geplante Projektumfang vollständig ist.

**Ergebnis:**

- Restliche Features umgesetzt: 6 (Kategorien farbig mit ANSI-Codes, abschaltbar über `FARBEN_AN`), 10 und 11 (Monatsbudget und Budgetverbrauch mit Prozent, Balken und Warnung), 12 bis 16 (Sparziele mit neuem Record `src/Sparziel.java`, eigenem Untermenü, Symbolen, Betrag hinzufügen/anpassen und Fortschrittsbalken) sowie 17 (Hauptmenü mit Sparziel-Bereich).
- `leseBetrag` um eine zweite Variante mit eigener Frage erweitert, bei der auch 0 erlaubt ist; Platzhalter „noch nicht implementiert“ entfernt.
- Kompiliert und mit Testeingaben (auch ungültigen) durchgespielt; alle 17 Features in `features.md` abgehakt, `manual.md` ergänzt.

---

## 11.12.2026 (3)

**Prompt:**

> Gleiche bitte README.md, features.md, manual.md und das Prompt-Protokoll mit dem aktuellen Code ab, damit die Dokumentation vollständig ist und nur noch Test und Video fehlen.

**Ergebnis:**

- `README.md` vom geplanten auf den fertigen Stand gebracht (Abschnitte „Funktionen“ und „Aufbau“ statt „Geplante Nutzung“).
- `features.md`, `manual.md` und dieses Protokoll mit dem Code abgeglichen; Schlusssatz in `features.md` und die Startanleitung in `manual.md` aktualisiert.
- Abgabe-Anforderungen aus Moodle geprüft: mindestens 5 Features fertig und abgehakt, Code kompiliert.

---

## 11.12.2026 (4) – nachträgliche Erweiterung

*Zusätzliche Änderung, die nicht in der ursprünglichen Featureliste (1–17) geplant war. Sie wurde nach Fertigstellung aller geplanten Features auf eigenen Wunsch ergänzt.*

**Prompt:**

> Das Monatsbudget gilt bisher nur für alle Ausgaben gemeinsam. Ergänze bitte die Möglichkeit, zusätzlich für einzelne Kategorien ein eigenes Budget festzulegen, und kennzeichne das in README und Prompt-Protokoll als nachträgliche Erweiterung.

**Ergebnis:**

- Neues, zusätzliches Feature 18 (in `features.md` als Erweiterung gekennzeichnet): Array `kategorieBudgets` (gleicher Index wie `kategorien`); Menüpunkt 7 heißt jetzt „Budget festlegen“ und bietet Gesamtbudget oder Budget pro Kategorie an, mit Hinweis, wenn die Kategorie-Budgets zusammen das Gesamtbudget übersteigen.
- Menüpunkt 8 zeigt jetzt Gesamtbudget und jede Kategorie mit Budget getrennt an; die Ausgabe einer Budgetzeile steckt in der neuen Methode `zeigeBudgetZeile`, damit sie nicht doppelt programmiert ist.
- Kompiliert und getestet (Budget setzen, überschreiten, wieder entfernen); `features.md`, `manual.md` und `README.md` ergänzt.

---

## 11.12.2026 (5) – nachträgliche Erweiterung

*Zusätzliche Änderung, die nicht in der ursprünglichen Featureliste (1–17) geplant war. Sie wurde nach Fertigstellung aller geplanten Features auf eigenen Wunsch ergänzt.*

**Prompt:**

> Erweitere bitte die Ansicht „Ausgaben pro Kategorie“: Für jede Kategorie soll angezeigt werden, ob ein Budget festgelegt ist und wie hoch es ist; bei Überschreitung soll der Betrag ausgewiesen werden. Zusätzlich soll beim Eintragen einer Ausgabe eine Warnung erscheinen, wenn dadurch ein Budget überschritten wird. Die Ausgabe soll trotzdem gespeichert werden. Bitte ebenfalls als nachträgliche Erweiterung dokumentieren.

**Ergebnis:**

- Neues, zusätzliches Feature 19: „Ausgaben pro Kategorie“ (Menü 6) zeigt pro Kategorie und für die Gesamtsumme die Budget-Spalte (`Budget: nein` oder Betrag) und rot, um wie viel ein Budget überschritten ist; neue Hilfsmethode `budgetText`.
- Neue Methode `warneBeiBudgetUeberschreitung`: Nach dem Speichern einer Ausgabe wird für deren Monat das Kategorie- und das Gesamtbudget geprüft; bei Überschreitung erscheint eine rote Warnung mit Betrag, die Ausgabe bleibt gespeichert.
- Kompiliert und getestet (Budget unterschritten, Kategorie- und Gesamtbudget überschritten); `features.md` (unter „Nachträgliche Erweiterung“), `README.md` und `manual.md` ergänzt.

---

## 11.12.2026 (6) – nachträgliche Änderung

*Optische Anpassung nach Fertigstellung, auf eigenen Wunsch.*

**Prompt:**

> Entferne bitte die #-Balken in der Ansicht „Budgetverbrauch“, da sie dort die Übersicht eher stören, und dokumentiere die Änderung im Prompt-Protokoll.

**Ergebnis:**

- In `zeigeBudgetZeile` die Zeile mit dem `#`-Fortschrittsbalken entfernt: Menü 8 „Budgetverbrauch“ zeigt jetzt nur noch Budget, Ausgegeben mit Prozent und Rest bzw. Überschreitung.
- Die Balken bei „Ausgaben pro Kategorie“ (Feature 9) und beim Sparfortschritt (Feature 16) bleiben unverändert, die Featureliste stimmt also weiterhin.
- Kompiliert und getestet; Beispiel in `manual.md` angepasst.

---

## 13.12.2026 (7) – nachträgliche Erweiterung

*Zusätzliche Änderung, die nicht in der ursprünglichen Featureliste (1–17) geplant war. Sie wurde nach Fertigstellung aller geplanten Features auf eigenen Wunsch ergänzt.*

**Prompt:**

> Ergänze bitte beim Eintragen einer Ausgabe eine Warnung, wenn im Monat mehr ausgegeben als eingenommen wurde. Die Ausgabe soll trotzdem gespeichert werden. Bitte als eigenes Feature und als nachträgliche Erweiterung dokumentieren.

**Ergebnis:**

- Neues, zusätzliches Feature 20: Methode `warneBeiMinus` berechnet nach dem Speichern einer Ausgabe für deren Monat Einnahmen minus Ausgaben und gibt bei einem negativen Ergebnis eine rote Warnung mit dem Betrag aus.
- Wiederverwendung der vorhandenen Methoden `summeEinnahmenImMonat` und `summeAusgabenImMonat`, damit nichts doppelt programmiert ist.
- Kompiliert und getestet; `features.md` (unter „Nachträgliche Erweiterung“), `README.md` und `manual.md` ergänzt.

---

## 13.12.2026 (8) – nachträgliche Änderung

*Ergänzung zu Feature 19, nach Fertigstellung auf eigenen Wunsch.*

**Prompt:**

> Ergänze bitte in der Ansicht „Ausgaben pro Kategorie“ eine zusätzliche Spalte, die zeigt, wie viel vom jeweiligen Budget noch übrig ist.

**Ergebnis:**

- Neue Spalte „Rest“ in Menü 6 für jede Kategorie und für die Gesamtsumme; neue Hilfsmethode `restText` (ohne Budget „Rest: -“, bei Überschreitung negativer Rest).
- Kompiliert und getestet (Budget eingehalten, überschritten, kein Budget); Beschreibung von Feature 19 in `features.md` sowie `README.md` und `manual.md` angepasst.

---

## 13.12.2026 (9) – nachträgliche Änderung

*Kleine Ergänzung nach Fertigstellung, auf eigenen Wunsch.*

**Prompt:**

> Zeige bitte in der Ansicht „Nach Kategorie anzeigen“ unter den Ausgaben zusätzlich an, ob für die Kategorie ein Budget festgelegt ist und wie hoch es ist.

**Ergebnis:**

- In `nachKategorieAnzeigen` unter der Liste die Zeile „Budget für diese Kategorie: … EUR pro Monat“ bzw. „nein“ ergänzt. Da diese Ansicht alle Monate zeigt, wird nur das Budget genannt und kein Rest berechnet.
- Kompiliert und getestet (mit und ohne Budget); `manual.md` angepasst.
