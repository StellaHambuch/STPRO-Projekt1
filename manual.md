# Bedienungsanleitung – Money Manager

## Voraussetzungen

- Java JDK 16 oder neuer (wegen `record`), getestet mit JDK 21 und 25
- Eine Konsole (PowerShell, Eingabeaufforderung oder das Terminal in IntelliJ)

## Kompilieren

Im Projektordner (dort, wo der Ordner `src` liegt) ausführen:

```
javac -encoding UTF-8 -d out src/*.java
```

Die kompilierten `.class`-Dateien landen im Ordner `out`.

## Starten

```
java -cp out MoneyManager
```

Falls Umlaute (ä, ö, ü) oder Symbole (🛒, 🚗 …) in der Konsole falsch angezeigt werden:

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
7 - Budget festlegen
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
  1 - 🛒 Lebensmittel
  2 - 🎮 Freizeit
  3 - 🚆 Transport
  4 - 🏠 Wohnen
  5 - 📦 Sonstiges
Nummer der Kategorie: 1
Datum (TT.MM.JJJJ): 05.11.2026
Beschreibung: Wocheneinkauf
Gespeichert: 05.11.2026 | 🛒 Lebensmittel | 12,50 EUR | Wocheneinkauf
Anzahl gespeicherter Ausgaben: 1
```

Regeln für die Eingaben:

- **Betrag:** Zahl größer als 0, Komma oder Punkt erlaubt (`12,50` oder `12.50`)
- **Kategorie:** Nummer von 1 bis 5
- **Datum:** genau im Format `TT.MM.JJJJ`, z. B. `05.11.2026` (nicht `5.11.2026`)
- **Beschreibung:** darf nicht leer sein

Ist für die Kategorie oder insgesamt ein Budget festgelegt (Menüpunkt 7) und wird es durch die neue Ausgabe
im Monat der Ausgabe überschritten, erscheint direkt nach dem Speichern eine rote Warnung mit dem Betrag.
Die Ausgabe bleibt trotzdem gespeichert.

```
Gespeichert: 14.11.2026 | 🎮 Freizeit | 45,00 EUR | Kino
Anzahl gespeicherter Ausgaben: 3
⚠ Achtung: Budget für Freizeit im Monat 11.2026 um 35,00 EUR überschritten (Budget 60,00 EUR, ausgegeben 95,00 EUR).
⚠ Achtung: Gesamtbudget im Monat 11.2026 um 7,50 EUR überschritten (Budget 100,00 EUR, ausgegeben 107,50 EUR).
```

Außerdem wird geprüft, ob im Monat der Ausgabe jetzt mehr ausgegeben als eingenommen wurde.
Dann erscheint ebenfalls eine rote Warnung; auch hier bleibt die Ausgabe gespeichert.

```
Gespeichert: 20.12.2026 | 📦 Sonstiges | 500,00 EUR | Laptop-Reparatur
Anzahl gespeicherter Ausgaben: 38
⚠ Achtung: Im Monat 12.2026 wurde 81,44 EUR mehr ausgegeben als eingenommen.
```

Hinweis: Alle Buchungen werden nur gespeichert, solange das Programm läuft.

### 2 – Einnahme eintragen (implementiert)

Fragt Betrag, Datum und Beschreibung ab. Es gelten dieselben Regeln wie bei Ausgaben, nur ohne Kategorie.

```
Deine Auswahl: 2
--- Neue Einnahme eintragen ---
Betrag in EUR (z. B. 12,50): 1200
Datum (TT.MM.JJJJ): 01.11.2026
Beschreibung: Gehalt
Gespeichert: 01.11.2026 | 💰 Einnahme | 1200,00 EUR | Gehalt
Anzahl gespeicherter Einnahmen: 1
```

### 3 – Alle Buchungen anzeigen (implementiert)

Listet zuerst alle Einnahmen, dann alle Ausgaben auf, jeweils mit Datum, Symbol, Kategorie, Betrag und Beschreibung.

```
Deine Auswahl: 3
--- Alle Buchungen ---
Einnahmen (1):
  01.11.2026 | 💰 Einnahme     |    1200,00 EUR | Gehalt
Ausgaben (2):
  05.11.2026 | 🛒 Lebensmittel |      12,50 EUR | Wocheneinkauf
  12.11.2026 | 🎮 Freizeit     |      40,00 EUR | Kino
```

### 4 – Nach Kategorie anzeigen (implementiert)

Man wählt eine Kategorie aus; angezeigt werden nur deren Ausgaben, die Summe und das Budget der Kategorie.

```
Deine Auswahl: 4
--- Ausgaben nach Kategorie ---
Kategorien:
  1 - 🛒 Lebensmittel
  2 - 🎮 Freizeit
  3 - 🚆 Transport
  4 - 🏠 Wohnen
  5 - 📦 Sonstiges
Nummer der Kategorie: 2
  12.11.2026 | 🎮 Freizeit     |      40,00 EUR | Kino
1 Ausgabe(n), Summe: 40,00 EUR
Budget für diese Kategorie: 60,00 EUR pro Monat
```

Unter der Liste steht, ob für die Kategorie ein Budget festgelegt ist (`Budget für diese Kategorie: nein`) und wie hoch es ist.

### Kategorien mit Symbolen (implementiert)

Jede Kategorie hat ein Symbol: 🛒 Lebensmittel, 🎮 Freizeit, 🚆 Transport, 🏠 Wohnen, 📦 Sonstiges.
Einnahmen werden mit 💰 markiert. Die Symbole erscheinen bei der Kategorieauswahl und in allen Listen.
Werden die Symbole als `?` angezeigt, das Programm mit `-Dstdout.encoding=UTF-8` starten (siehe oben)
oder das Terminal in IntelliJ verwenden.

### 5 – Monatsübersicht anzeigen (implementiert)

Man gibt einen Monat im Format `MM.JJJJ` ein. Das Programm zeigt die Summe der Einnahmen,
der Ausgaben und den verbleibenden Betrag. Ist der Betrag negativ, erscheint ein Hinweis.

```
Deine Auswahl: 5
--- Monatsübersicht ---
Monat (MM.JJJJ): 11.2026
Monat 11.2026:
  Einnahmen:     1200,00 EUR
  Ausgaben:        82,50 EUR
  Verbleibt:     1117,50 EUR
```

### 6 – Ausgaben pro Kategorie mit Textgrafik (implementiert)

Für einen Monat wird die Summe jeder Kategorie angezeigt, dazu ein Balken aus `#`.
Die Kategorie mit den höchsten Ausgaben bekommt den längsten Balken (30 Zeichen).
Neben jeder Kategorie und bei der Gesamtsumme steht, ob ein Budget festgelegt ist (`Budget: nein`)
oder wie hoch es ist, und in der Spalte `Rest`, wie viel davon noch übrig ist (`Rest: -` ohne Budget).
Ist ein Budget überschritten, wird der Rest negativ und darunter steht rot, um wie viel.

```
Deine Auswahl: 6
--- Ausgaben pro Kategorie ---
Monat (MM.JJJJ): 12.2026
Monat 12.2026:
  🛒 Lebensmittel     336,25 EUR  Budget: 340,00 EUR    Rest: 3,75 EUR       ################
  🎮 Freizeit         175,79 EUR  Budget: 160,00 EUR    Rest: -15,79 EUR     ########
     ⚠ Budget um 15,79 EUR überschritten
  🚆 Transport        184,60 EUR  Budget: 190,00 EUR    Rest: 5,40 EUR       #########
  🏠 Wohnen           639,70 EUR  Budget: 650,00 EUR    Rest: 10,30 EUR      ##############################
  📦 Sonstiges        245,10 EUR  Budget: nein          Rest: -              ###########
  Gesamt             1581,44 EUR  Budget: 1600,00 EUR   Rest: 18,56 EUR
```

### Farben (implementiert)

Jede Kategorie wird in einer eigenen Farbe angezeigt: Lebensmittel grün, Freizeit magenta,
Transport blau, Wohnen gelb, Sonstiges türkis. Warnungen erscheinen rot, positive Meldungen grün.
Das funktioniert im Terminal von IntelliJ, im Windows Terminal und in PowerShell 7.
Erscheinen stattdessen Zeichen wie `[32m`, in `MoneyManager.java` die Konstante `FARBEN_AN` auf `false` setzen.

### 7 – Budget festlegen (implementiert)

Zuerst werden die aktuellen Budgets angezeigt. Dann wählt man, was festgelegt werden soll:

- **1 – Gesamtbudget für den Monat:** gilt für alle Ausgaben zusammen.
- **2 – Budget für eine Kategorie:** Kategorie auswählen und Betrag eingeben. Mit `0` wird das Budget der Kategorie wieder entfernt.
  Ergeben die Kategorie-Budgets zusammen mehr als das Gesamtbudget, erscheint ein Hinweis.
- **0 – Abbrechen**

Die Budgets gelten für jeden Monat, bis neue festgelegt werden.

```
Deine Auswahl: 7
--- Budget festlegen ---
Gesamtbudget: 300,00 EUR
1 - Gesamtbudget für den Monat
2 - Budget für eine Kategorie
0 - Abbrechen
Deine Auswahl: 2
Kategorien:
  1 - 🛒 Lebensmittel
  2 - 🎮 Freizeit
  ...
Nummer der Kategorie: 2
Budget für Freizeit in EUR (0 = kein Budget): 60
Budget für 🎮 Freizeit gespeichert: 60,00 EUR
```

### 8 – Budgetverbrauch anzeigen (implementiert)

Für einen Monat wird zuerst das Gesamtbudget und danach jede Kategorie mit eigenem Budget angezeigt:
Budget, Ausgaben, verbrauchte Prozent und Rest. Überschreitungen erscheinen als rote Warnung.
Ist noch gar kein Budget festgelegt, kommt ein Hinweis auf Menüpunkt 7.

```
Deine Auswahl: 8
--- Budgetverbrauch ---
Monat (MM.JJJJ): 11.2026
Monat 11.2026:
Gesamt
  Budget:          300,00 EUR
  Ausgegeben:      102,50 EUR (34,2 %)
  Noch übrig:      197,50 EUR
Pro Kategorie
🎮 Freizeit
  Budget:           60,00 EUR
  Ausgegeben:       90,00 EUR (150,0 %)
  ACHTUNG: Budget um 30,00 EUR überschritten!
```

### 9 – Sparziele verwalten (implementiert)

Öffnet einen eigenen Menübereich:

```
----- Sparziele -----
1 - Neues Sparziel anlegen
2 - Betrag zu einem Sparziel hinzufügen
3 - Gesparten Betrag anpassen
4 - Sparfortschritt anzeigen
0 - Zurück zum Hauptmenü
```

**1 – Neues Sparziel anlegen:** Name, Symbol (🚗 Auto, 👗 Kleidung, 🌴 Urlaub, 🏠 Wohnung, 💻 Technik, 🎁 Sonstiges),
Zielbetrag und bereits gesparter Betrag (0 ist erlaubt).

```
Deine Auswahl: 1
--- Neues Sparziel ---
Name des Ziels (z. B. Auto): Auto
Symbole:
  1 - 🚗 Auto
  ...
Nummer des Symbols: 1
Zielbetrag in EUR: 5000
Bereits gespart in EUR (0 wenn noch nichts): 1200
Sparziel angelegt: 🚗 Auto (1200,00 von 5000,00 EUR)
```

**2 – Betrag hinzufügen:** Ziel auswählen und einen Betrag eingeben, der zum Gesparten dazugerechnet wird.

**3 – Gesparten Betrag anpassen:** Ziel auswählen und den gesparten Betrag auf einen neuen Wert setzen.

**4 – Sparfortschritt anzeigen:** Für jedes Ziel gespart, fehlend, Prozent und Balken. Erreichte Ziele werden markiert.

```
--- Sparfortschritt ---
🚗 Auto
   Gespart: 1000,00 von 5000,00 EUR, es fehlen noch 4000,00 EUR
   [####................]  20,0 %
🌴 Urlaub
   Gespart: 900,00 von 800,00 EUR, es fehlen noch 0,00 EUR
   [####################] 112,5 %
   ✅ Ziel erreicht!
```

**0 – Zurück** führt wieder ins Hauptmenü.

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
