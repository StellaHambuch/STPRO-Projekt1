# Bedienungsanleitung – Money Manager

## Voraussetzungen

- Java JDK 16 oder neuer (wegen `record`), getestet mit JDK 25
- Eine Konsole (PowerShell, Eingabeaufforderung oder das Terminal in IntelliJ)

## Kompilieren

Im Projektordner (`STPRO-Projekt`) ausführen:

```
javac -encoding UTF-8 -d out src/*.java
```

Die kompilierten `.class`-Dateien landen im Ordner `out`.

## Starten

```
java -cp out MoneyManager
```

Falls Umlaute (ä, ö, ü) in der Konsole falsch angezeigt werden:

```
java -Dstdout.encoding=UTF-8 -cp out MoneyManager
```

Alternativ in IntelliJ: `MoneyManager.java` öffnen und auf den grünen Pfeil neben `main` klicken.

## Bedienung

Nach dem Start erscheint das Hauptmenü. Man gibt die Nummer einer Option ein und drückt Enter.

```
----- Hauptmenü -----
1 - Ausgabe eintragen
2 - Einnahme eintragen
3 - Alle Buchungen anzeigen
4 - Nach Kategorie anzeigen
5 - Monatsübersicht anzeigen
6 - Ausgaben pro Kategorie
7 - Monatsbudget festlegen
8 - Budgetverbrauch anzeigen
9 - Sparziele verwalten
0 - Beenden
```

### 1 – Ausgabe eintragen (implementiert)

Das Programm fragt nacheinander Betrag, Kategorie, Datum und Beschreibung ab.
Ungültige Eingaben werden erkannt und die Frage wird wiederholt.

Beispiel:

```
Deine Auswahl: 1
--- Neue Ausgabe eintragen ---
Betrag in EUR (z. B. 12,50): 12,50
Kategorien:
  1 - Lebensmittel
  2 - Freizeit
  3 - Transport
  4 - Wohnen
  5 - Sonstiges
Nummer der Kategorie: 1
Datum (TT.MM.JJJJ): 05.11.2026
Beschreibung: Wocheneinkauf
Gespeichert: 05.11.2026 | Lebensmittel | 12,50 EUR | Wocheneinkauf
Anzahl gespeicherter Ausgaben: 1
```

Regeln für die Eingaben:

- **Betrag:** Zahl größer als 0, Komma oder Punkt erlaubt (`12,50` oder `12.50`)
- **Kategorie:** Nummer von 1 bis 5
- **Datum:** genau im Format `TT.MM.JJJJ`, z. B. `05.11.2026` (nicht `5.11.2026`)
- **Beschreibung:** darf nicht leer sein

Hinweis: Die Ausgaben werden nur gespeichert, solange das Programm läuft.

### 2 bis 9 – noch nicht implementiert

Diese Optionen sind bereits im Menü vorhanden, zeigen aber nur einen Hinweis.

Beispiel:

```
Deine Auswahl: 2
"Einnahme eintragen" ist noch nicht implementiert.
```

Das gilt genauso für 3 (Alle Buchungen anzeigen), 4 (Nach Kategorie anzeigen),
5 (Monatsübersicht anzeigen), 6 (Ausgaben pro Kategorie), 7 (Monatsbudget festlegen),
8 (Budgetverbrauch anzeigen) und 9 (Sparziele verwalten).

### 0 – Beenden

```
Deine Auswahl: 0
Programm beendet. Auf Wiedersehen!
```

### Ungültige Menüauswahl

```
Deine Auswahl: x
Ungültige Auswahl. Bitte eine Zahl von 0 bis 9 eingeben.
```
