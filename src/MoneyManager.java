import java.util.Scanner;

// Hauptprogramm des Money Managers.
// Zeigt ein Konsolenmenü an und ruft je nach Auswahl die passende Methode auf.
public class MoneyManager {

    // Maximale Anzahl an Ausgaben, die gespeichert werden können
    static final int MAX_AUSGABEN = 100;

    // Array für alle eingetragenen Ausgaben und Zähler, wie viele schon belegt sind
    static Ausgabe[] ausgaben = new Ausgabe[MAX_AUSGABEN];
    static int anzahlAusgaben = 0;

    // Feste Liste der Kategorien, aus denen bei einer Ausgabe gewählt wird
    static String[] kategorien = {"Lebensmittel", "Freizeit", "Transport", "Wohnen", "Sonstiges"};

    // Ein gemeinsamer Scanner für alle Eingaben über die Tastatur
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Willkommen beim Money Manager ===");

        boolean laeuft = true;
        // Hauptschleife: Menü wird so lange angezeigt, bis 0 gewählt wird
        while (laeuft) {
            zeigeMenue();
            String auswahl = scanner.nextLine().trim();

            if (auswahl.equals("1")) {
                ausgabeEintragen();
            } else if (auswahl.equals("2")) {
                nochNichtImplementiert("Einnahme eintragen");
            } else if (auswahl.equals("3")) {
                nochNichtImplementiert("Alle Buchungen anzeigen");
            } else if (auswahl.equals("4")) {
                nochNichtImplementiert("Nach Kategorie anzeigen");
            } else if (auswahl.equals("5")) {
                nochNichtImplementiert("Monatsübersicht anzeigen");
            } else if (auswahl.equals("6")) {
                nochNichtImplementiert("Ausgaben pro Kategorie");
            } else if (auswahl.equals("7")) {
                nochNichtImplementiert("Monatsbudget festlegen");
            } else if (auswahl.equals("8")) {
                nochNichtImplementiert("Budgetverbrauch anzeigen");
            } else if (auswahl.equals("9")) {
                nochNichtImplementiert("Sparziele verwalten");
            } else if (auswahl.equals("0")) {
                laeuft = false;
            } else {
                System.out.println("Ungültige Auswahl. Bitte eine Zahl von 0 bis 9 eingeben.");
            }
        }

        System.out.println("Programm beendet. Auf Wiedersehen!");
    }

    // Gibt das Hauptmenü auf der Konsole aus
    static void zeigeMenue() {
        System.out.println();
        System.out.println("----- Hauptmenü -----");
        System.out.println("1 - Ausgabe eintragen");
        System.out.println("2 - Einnahme eintragen");
        System.out.println("3 - Alle Buchungen anzeigen");
        System.out.println("4 - Nach Kategorie anzeigen");
        System.out.println("5 - Monatsübersicht anzeigen");
        System.out.println("6 - Ausgaben pro Kategorie");
        System.out.println("7 - Monatsbudget festlegen");
        System.out.println("8 - Budgetverbrauch anzeigen");
        System.out.println("9 - Sparziele verwalten");
        System.out.println("0 - Beenden");
        System.out.print("Deine Auswahl: ");
    }

    // Platzhalter für Funktionen, die noch programmiert werden
    static void nochNichtImplementiert(String name) {
        System.out.println("\"" + name + "\" ist noch nicht implementiert.");
    }

    // Feature 1: Fragt alle Angaben einer Ausgabe ab und speichert sie im Array
    static void ausgabeEintragen() {
        // Prüfen, ob im Array noch Platz ist
        if (anzahlAusgaben >= MAX_AUSGABEN) {
            System.out.println("Speicher voll: Es können keine weiteren Ausgaben eingetragen werden.");
            return;
        }

        System.out.println();
        System.out.println("--- Neue Ausgabe eintragen ---");
        double betrag = leseBetrag();
        String kategorie = leseKategorie();
        String datum = leseDatum();
        String beschreibung = leseText("Beschreibung: ");

        // Neue Ausgabe erstellen und an der nächsten freien Stelle speichern
        Ausgabe neueAusgabe = new Ausgabe(betrag, kategorie, datum, beschreibung);
        ausgaben[anzahlAusgaben] = neueAusgabe;
        anzahlAusgaben++;

        System.out.println("Gespeichert: " + datum + " | " + kategorie + " | "
                + String.format("%.2f", betrag) + " EUR | " + beschreibung);
        System.out.println("Anzahl gespeicherter Ausgaben: " + anzahlAusgaben);
    }

    // Liest einen Betrag größer als 0 ein; fragt so lange nach, bis die Eingabe gültig ist
    static double leseBetrag() {
        while (true) {
            System.out.print("Betrag in EUR (z. B. 12,50): ");
            // Komma durch Punkt ersetzen, damit auch "12,50" funktioniert
            String eingabe = scanner.nextLine().trim().replace(",", ".");
            try {
                double betrag = Double.parseDouble(eingabe);
                if (betrag > 0) {
                    return betrag;
                }
                System.out.println("Der Betrag muss größer als 0 sein.");
            } catch (NumberFormatException e) {
                // Wird ausgelöst, wenn die Eingabe keine Zahl ist
                System.out.println("Bitte eine gültige Zahl eingeben.");
            }
        }
    }

    // Zeigt die Kategorien nummeriert an und gibt die gewählte Kategorie zurück
    static String leseKategorie() {
        while (true) {
            System.out.println("Kategorien:");
            for (int i = 0; i < kategorien.length; i++) {
                System.out.println("  " + (i + 1) + " - " + kategorien[i]);
            }
            System.out.print("Nummer der Kategorie: ");
            String eingabe = scanner.nextLine().trim();

            // Eingabe mit jeder gültigen Nummer vergleichen
            for (int i = 0; i < kategorien.length; i++) {
                if (eingabe.equals(String.valueOf(i + 1))) {
                    return kategorien[i];
                }
            }
            System.out.println("Ungültige Nummer. Bitte erneut wählen.");
        }
    }

    // Liest ein Datum im Format TT.MM.JJJJ ein und prüft den Aufbau
    static String leseDatum() {
        while (true) {
            System.out.print("Datum (TT.MM.JJJJ): ");
            String datum = scanner.nextLine().trim();
            if (istGueltigesDatum(datum)) {
                return datum;
            }
            System.out.println("Ungültiges Datum. Beispiel: 05.11.2026");
        }
    }

    // Prüft einfach: 10 Zeichen, Punkte an Stelle 3 und 6, sonst nur Ziffern,
    // Tag zwischen 1 und 31, Monat zwischen 1 und 12
    static boolean istGueltigesDatum(String datum) {
        if (datum.length() != 10) {
            return false;
        }
        for (int i = 0; i < datum.length(); i++) {
            char zeichen = datum.charAt(i);
            if (i == 2 || i == 5) {
                if (zeichen != '.') {
                    return false;
                }
            } else if (!Character.isDigit(zeichen)) {
                return false;
            }
        }
        int tag = Integer.parseInt(datum.substring(0, 2));
        int monat = Integer.parseInt(datum.substring(3, 5));
        return tag >= 1 && tag <= 31 && monat >= 1 && monat <= 12;
    }

    // Liest einen Text ein, der nicht leer sein darf
    static String leseText(String frage) {
        while (true) {
            System.out.print(frage);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Die Eingabe darf nicht leer sein.");
        }
    }
}
