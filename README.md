

# Money Manager

**Autorin:** Stella Hambuch


## Projektbeschreibung

Der Money Manager ist ein Java-Konsolenprogramm, mit dem persönliche Ausgaben und Einnahmen erfasst und übersichtlich verwaltet werden können. Zu jeder Buchung können ein Betrag, ein Datum und eine kurze Beschreibung gespeichert werden; Ausgaben erhalten außerdem eine Kategorie. Kategorien wie Lebensmittel, Freizeit oder Transport sind durch Symbole und, sofern die Konsole dies unterstützt, Farben leichter erkennbar.

Das Projekt wurde im Rahmen der Lehrveranstaltung Strukturierte Programmierung (FH Technikum Wien, WS 2026/27) schrittweise entwickelt. Ziel ist es, die Grundlagen der strukturierten Programmierung in Java praktisch anzuwenden und dabei den Einsatz von generativer KI beim Programmieren kennenzulernen.

## Funktionen

Das Programm wird über ein Konsolenmenü bedient. Alle 17 ursprünglich geplanten Features aus [features.md](features.md) sind umgesetzt, dazu drei nachträgliche Erweiterungen (Features 18 bis 20):

- **Buchungen:** Einnahmen und Ausgaben mit Betrag, Datum und Beschreibung erfassen; Ausgaben bekommen eine Kategorie (Lebensmittel, Freizeit, Transport, Wohnen, Sonstiges).
- **Anzeigen:** alle Buchungen auflisten oder nur die Ausgaben einer Kategorie. Jede Kategorie hat ein Symbol (z. B. 🛒, 🎮, 🚆) und eine eigene Farbe.
- **Auswertung:** Monatsübersicht mit Einnahmen, Ausgaben und verbleibendem Betrag sowie Ausgaben pro Kategorie als Balkengrafik aus `#`.
- **Budget:** ein Gesamtbudget festlegen und sehen, wie viel Prozent davon verbraucht sind; eine Überschreitung wird rot angezeigt.
- **Budget pro Kategorie (nachträgliche Erweiterung):** zusätzlich für einzelne Kategorien ein eigenes Budget festlegen; der Budgetverbrauch zeigt dann jede dieser Kategorien getrennt an. Diese Änderung war nicht Teil der ursprünglichen Planung und wurde nach Fertigstellung der geplanten Features ergänzt (siehe [prompts.md](prompts.md), Eintrag 11.12.2026 (4)).
- **Budget-Hinweise (nachträgliche Erweiterung):** „Ausgaben pro Kategorie“ zeigt bei jeder Kategorie und bei der Gesamtsumme, ob ein Budget festgelegt ist, wie hoch es ist, wie viel davon noch übrig ist und um wie viel es überschritten wurde. Auch „Nach Kategorie anzeigen“ nennt unter der Liste das Budget der gewählten Kategorie (oder „nein“). Beim Eintragen einer Ausgabe erscheint eine Warnung, wenn dadurch ein Budget überschritten wird; gespeichert wird die Ausgabe trotzdem. Auch diese Änderung war nicht ursprünglich geplant (siehe [prompts.md](prompts.md), Einträge 11.12.2026 (5) sowie 13.12.2026 (8) und (9)).
- **Warnung bei Minus (nachträgliche Erweiterung):** Wird beim Eintragen einer Ausgabe im selben Monat mehr ausgegeben als eingenommen, erscheint eine Warnung mit dem Betrag des Minus; die Ausgabe wird trotzdem gespeichert. Auch diese Änderung war nicht ursprünglich geplant (siehe [prompts.md](prompts.md), Eintrag 13.12.2026 (7)).
- **Sparziele:** in einem eigenen Menübereich mehrere Ziele mit Symbol, Zielbetrag und gespartem Betrag anlegen, Beträge ergänzen oder anpassen und den Fortschritt in Prozent und als Balken anzeigen.

Die Daten werden nur gespeichert, solange das Programm läuft.

## Aufbau

- `src/MoneyManager.java` – Hauptprogramm mit Menüs und allen Methoden
- `src/Ausgabe.java`, `src/Einnahme.java`, `src/Sparziel.java` – Records für die gespeicherten Daten (jeweils in einem Array abgelegt)
- [features.md](features.md) – Featureliste mit Häkchen
- [manual.md](manual.md) – Kompilieren, Starten und Bedienung mit Beispielen
- [agents.md](agents.md) – Hinweise für KI-Agenten
- [prompts.md](prompts.md) – Prompt-Protokoll

## Technische Vorgaben

- Umsetzung in Java als Konsolenprogramm
- Strukturierte Programmierung mit Methoden und übersichtlichem Ablauf
- Für Buchungen dürfen Records oder einfache Klassen verwendet werden.
- Daten werden in Arrays gespeichert.
- Keine Abstraktionen, Vererbung, Collections oder sonstigen höheren Java-Features verwenden.
- Die Kategorien werden farblich dargestellt, sofern die Konsole ANSI-Farben unterstützt.
- Monatsübersicht, Diagramme und Sparziel-Bereich sind als einfache Konsolenausgabe umgesetzt; es gibt kein grafisches Fenster.

## Vorgehen

Das Projekt wurde schrittweise mit Unterstützung generativer KI (Claude) entwickelt. Alle Prompts und die daraus entstandenen Änderungen sind in [prompts.md](prompts.md) protokolliert. Wie das Programm kompiliert, gestartet und bedient wird, steht in [manual.md](manual.md).
