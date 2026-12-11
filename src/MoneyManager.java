import java.util.Scanner;

// Hauptprogramm des Money Managers.
// Zeigt ein Konsolenmenü an und ruft je nach Auswahl die passende Methode auf.
public class MoneyManager {

    // Maximale Anzahl an Ausgaben, die gespeichert werden können
    static final int MAX_AUSGABEN = 100;

    // Array für alle eingetragenen Ausgaben und Zähler, wie viele schon belegt sind
    static Ausgabe[] ausgaben = new Ausgabe[MAX_AUSGABEN];
    static int anzahlAusgaben = 0;

    // Maximale Anzahl an Einnahmen, die gespeichert werden können
    static final int MAX_EINNAHMEN = 100;

    // Array für alle eingetragenen Einnahmen und Zähler, wie viele schon belegt sind
    static Einnahme[] einnahmen = new Einnahme[MAX_EINNAHMEN];
    static int anzahlEinnahmen = 0;

    // Feste Liste der Kategorien, aus denen bei einer Ausgabe gewählt wird
    static String[] kategorien = {"Lebensmittel", "Freizeit", "Transport", "Wohnen", "Sonstiges"};

    // Feature 5: Symbol zu jeder Kategorie. Gleicher Index wie im Array kategorien,
    // also gehört symbole[0] zu kategorien[0] (Lebensmittel) usw.
    static String[] symbole = {"🛒", "🎮", "🚆", "🏠", "📦"};

    // Länge des längsten Balkens in der Textgrafik (in Zeichen)
    static final int MAX_BALKEN = 30;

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
                einnahmeEintragen();
            } else if (auswahl.equals("3")) {
                alleBuchungenAnzeigen();
            } else if (auswahl.equals("4")) {
                nachKategorieAnzeigen();
            } else if (auswahl.equals("5")) {
                monatsuebersichtAnzeigen();
            } else if (auswahl.equals("6")) {
                ausgabenProKategorieAnzeigen();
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

        System.out.println("Gespeichert: " + datum + " | " + symbolZuKategorie(kategorie) + " " + kategorie
                + " | " + formatiereBetrag(betrag) + " EUR | " + beschreibung);
        System.out.println("Anzahl gespeicherter Ausgaben: " + anzahlAusgaben);
    }

    // Feature 2: Fragt Betrag, Datum und Beschreibung einer Einnahme ab und speichert sie im Array
    static void einnahmeEintragen() {
        // Prüfen, ob im Array noch Platz ist
        if (anzahlEinnahmen >= MAX_EINNAHMEN) {
            System.out.println("Speicher voll: Es können keine weiteren Einnahmen eingetragen werden.");
            return;
        }

        System.out.println();
        System.out.println("--- Neue Einnahme eintragen ---");
        double betrag = leseBetrag();
        String datum = leseDatum();
        String beschreibung = leseText("Beschreibung: ");

        // Neue Einnahme erstellen und an der nächsten freien Stelle speichern
        einnahmen[anzahlEinnahmen] = new Einnahme(betrag, datum, beschreibung);
        anzahlEinnahmen++;

        System.out.println("Gespeichert: " + datum + " | 💰 Einnahme | "
                + formatiereBetrag(betrag) + " EUR | " + beschreibung);
        System.out.println("Anzahl gespeicherter Einnahmen: " + anzahlEinnahmen);
    }

    // Feature 3: Listet zuerst alle Einnahmen und dann alle Ausgaben auf
    static void alleBuchungenAnzeigen() {
        System.out.println();
        System.out.println("--- Alle Buchungen ---");

        if (anzahlEinnahmen == 0 && anzahlAusgaben == 0) {
            System.out.println("Es wurden noch keine Buchungen eingetragen.");
            return;
        }

        System.out.println("Einnahmen (" + anzahlEinnahmen + "):");
        if (anzahlEinnahmen == 0) {
            System.out.println("  keine");
        }
        for (int i = 0; i < anzahlEinnahmen; i++) {
            zeigeEinnahme(einnahmen[i]);
        }

        System.out.println("Ausgaben (" + anzahlAusgaben + "):");
        if (anzahlAusgaben == 0) {
            System.out.println("  keine");
        }
        for (int i = 0; i < anzahlAusgaben; i++) {
            zeigeAusgabe(ausgaben[i]);
        }
    }

    // Feature 4: Fragt eine Kategorie ab und zeigt nur die Ausgaben dieser Kategorie
    static void nachKategorieAnzeigen() {
        System.out.println();
        System.out.println("--- Ausgaben nach Kategorie ---");
        String kategorie = leseKategorie();

        int gefunden = 0;
        double summe = 0;
        // Alle Ausgaben durchgehen und nur die passenden ausgeben
        for (int i = 0; i < anzahlAusgaben; i++) {
            if (ausgaben[i].kategorie().equals(kategorie)) {
                zeigeAusgabe(ausgaben[i]);
                gefunden++;
                summe += ausgaben[i].betrag();
            }
        }

        if (gefunden == 0) {
            System.out.println("Keine Ausgaben in der Kategorie " + symbolZuKategorie(kategorie) + " " + kategorie + ".");
        } else {
            System.out.println(gefunden + " Ausgabe(n), Summe: " + formatiereBetrag(summe) + " EUR");
        }
    }

    // Feature 7: Fasst Einnahmen und Ausgaben eines Monats zusammen
    static void monatsuebersichtAnzeigen() {
        System.out.println();
        System.out.println("--- Monatsübersicht ---");
        String monat = leseMonat();

        double summeEinnahmen = summeEinnahmenImMonat(monat);
        double summeAusgaben = summeAusgabenImMonat(monat);
        double rest = summeEinnahmen - summeAusgaben;

        System.out.println("Monat " + monat + ":");
        System.out.println("  Einnahmen:  " + String.format("%10s", formatiereBetrag(summeEinnahmen)) + " EUR");
        System.out.println("  Ausgaben:   " + String.format("%10s", formatiereBetrag(summeAusgaben)) + " EUR");
        System.out.println("  Verbleibt:  " + String.format("%10s", formatiereBetrag(rest)) + " EUR");
        if (rest < 0) {
            System.out.println("  Achtung: In diesem Monat wurde mehr ausgegeben als eingenommen!");
        }
    }

    // Feature 8 und 9: Summe pro Kategorie für einen Monat, mit Balken aus # als Textgrafik
    static void ausgabenProKategorieAnzeigen() {
        System.out.println();
        System.out.println("--- Ausgaben pro Kategorie ---");
        String monat = leseMonat();

        // summen[i] gehört zu kategorien[i]
        double[] summen = new double[kategorien.length];
        for (int i = 0; i < anzahlAusgaben; i++) {
            if (istImMonat(ausgaben[i].datum(), monat)) {
                int index = indexDerKategorie(ausgaben[i].kategorie());
                summen[index] += ausgaben[i].betrag();
            }
        }

        // Größte Summe suchen, damit der längste Balken MAX_BALKEN Zeichen lang wird
        double maximum = 0;
        for (int i = 0; i < summen.length; i++) {
            if (summen[i] > maximum) {
                maximum = summen[i];
            }
        }

        if (maximum == 0) {
            System.out.println("Im Monat " + monat + " gibt es keine Ausgaben.");
            return;
        }

        System.out.println("Monat " + monat + ":");
        for (int i = 0; i < kategorien.length; i++) {
            // Balkenlänge im Verhältnis zur größten Summe (Dreisatz)
            int laenge = (int) Math.round(summen[i] / maximum * MAX_BALKEN);
            System.out.println("  " + symbole[i] + " " + String.format("%-13s", kategorien[i])
                    + String.format("%10s", formatiereBetrag(summen[i])) + " EUR  " + balken(laenge));
        }
    }

    // Gibt eine Ausgabe in einer Zeile aus
    static void zeigeAusgabe(Ausgabe a) {
        System.out.println("  " + a.datum() + " | " + symbolZuKategorie(a.kategorie()) + " "
                + String.format("%-12s", a.kategorie()) + " | "
                + String.format("%10s", formatiereBetrag(a.betrag())) + " EUR | " + a.beschreibung());
    }

    // Gibt eine Einnahme in einer Zeile aus
    static void zeigeEinnahme(Einnahme e) {
        System.out.println("  " + e.datum() + " | 💰 " + String.format("%-12s", "Einnahme") + " | "
                + String.format("%10s", formatiereBetrag(e.betrag())) + " EUR | " + e.beschreibung());
    }

    // Summe aller Einnahmen, deren Datum im angegebenen Monat (MM.JJJJ) liegt
    static double summeEinnahmenImMonat(String monat) {
        double summe = 0;
        for (int i = 0; i < anzahlEinnahmen; i++) {
            if (istImMonat(einnahmen[i].datum(), monat)) {
                summe += einnahmen[i].betrag();
            }
        }
        return summe;
    }

    // Summe aller Ausgaben, deren Datum im angegebenen Monat (MM.JJJJ) liegt
    static double summeAusgabenImMonat(String monat) {
        double summe = 0;
        for (int i = 0; i < anzahlAusgaben; i++) {
            if (istImMonat(ausgaben[i].datum(), monat)) {
                summe += ausgaben[i].betrag();
            }
        }
        return summe;
    }

    // Ein Datum TT.MM.JJJJ liegt im Monat MM.JJJJ, wenn es ab Stelle 3 gleich ist
    // Beispiel: "05.11.2026".substring(3) ergibt "11.2026"
    static boolean istImMonat(String datum, String monat) {
        return datum.substring(3).equals(monat);
    }

    // Liest einen Monat im Format MM.JJJJ ein, z. B. 11.2026
    static String leseMonat() {
        while (true) {
            System.out.print("Monat (MM.JJJJ): ");
            String monat = scanner.nextLine().trim();
            // Trick: "01." davor setzen und dann wie ein normales Datum prüfen
            if (istGueltigesDatum("01." + monat)) {
                return monat;
            }
            System.out.println("Ungültiger Monat. Beispiel: 11.2026");
        }
    }

    // Sucht die Position einer Kategorie im Array kategorien
    static int indexDerKategorie(String kategorie) {
        for (int i = 0; i < kategorien.length; i++) {
            if (kategorien[i].equals(kategorie)) {
                return i;
            }
        }
        return kategorien.length - 1; // sollte nicht passieren: dann "Sonstiges"
    }

    // Feature 5: Gibt das Symbol zur Kategorie zurück
    static String symbolZuKategorie(String kategorie) {
        return symbole[indexDerKategorie(kategorie)];
    }

    // Baut einen Balken aus so vielen #-Zeichen, wie laenge angibt
    static String balken(int laenge) {
        String ergebnis = "";
        for (int i = 0; i < laenge; i++) {
            ergebnis += "#";
        }
        return ergebnis;
    }

    // Formatiert einen Betrag mit zwei Nachkommastellen, z. B. 12,50
    static String formatiereBetrag(double betrag) {
        return String.format("%.2f", betrag);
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
                System.out.println("  " + (i + 1) + " - " + symbole[i] + " " + kategorien[i]);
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
