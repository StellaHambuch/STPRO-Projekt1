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

Man wählt eine Kategorie aus; angezeigt werden nur deren Ausgaben und die Summe.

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
```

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

```
Deine Auswahl: 6
--- Ausgaben pro Kategorie ---
Monat (MM.JJJJ): 11.2026
Monat 11.2026:
  🛒 Lebensmittel      12,50 EUR  #########
  🎮 Freizeit          40,00 EUR  ##############################
  🚆 Transport         30,00 EUR  #######################
  🏠 Wohnen             0,00 EUR  
  📦 Sonstiges          0,00 EUR  
```

### Farben (implementiert)

Jede Kategorie wird in einer eigenen Farbe angezeigt: Lebensmittel grün, Freizeit magenta,
Transport blau, Wohnen gelb, Sonstiges türkis. Warnungen erscheinen rot, positive Meldungen grün.
Das funktioniert im Terminal von IntelliJ, im Windows Terminal und in PowerShell 7.
Erscheinen stattdessen Zeichen wie `[32m`, in `MoneyManager.java` die Konstante `FARBEN_AN` auf `false` setzen.

### 7 – Monatsbudget festlegen (implementiert)

Man gibt ein Gesamtbudget für einen Monat ein. Es gilt für jeden Monat, bis ein neues festgelegt wird.

```
Deine Auswahl: 7
--- Monatsbudget festlegen ---
Neues Monatsbudget in EUR: 200
Monatsbudget gespeichert: 200,00 EUR
```

### 8 – Budgetverbrauch anzeigen (implementiert)

Für einen Monat werden Budget, Ausgaben, verbrauchte Prozent (mit Balken) und der Rest angezeigt.
Ist das Budget überschritten, erscheint eine rote Warnung. Ohne festgelegtes Budget kommt ein Hinweis auf Menüpunkt 7.

```
Deine Auswahl: 8
--- Budgetverbrauch ---
Monat (MM.JJJJ): 11.2026
Monat 11.2026:
  Budget:          200,00 EUR
  Ausgegeben:      102,50 EUR (51,2 %)
  [##########..........]  51,2 %
  Noch übrig:       97,50 EUR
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
