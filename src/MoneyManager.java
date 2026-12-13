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

    // Feature 6: ANSI-Farbcodes für die Konsole, gleicher Index wie kategorien.
    // Die meisten Konsolen (IntelliJ, Windows Terminal, PowerShell 7) verstehen diese Codes.
    // Zeigt die Konsole stattdessen Zeichen wie [32m an, FARBEN_AN auf false setzen.
    static final boolean FARBEN_AN = true;
    static final String RESET = "\u001B[0m";
    static final String ROT = "\u001B[31m";
    static final String GRUEN = "\u001B[32m";
    static String[] farben = {
            "\u001B[32m", // Lebensmittel: grün
            "\u001B[35m", // Freizeit: magenta
            "\u001B[34m", // Transport: blau
            "\u001B[33m", // Wohnen: gelb
            "\u001B[36m"  // Sonstiges: türkis
    };

    // Feature 10: Monatsbudget (0 bedeutet: noch kein Budget festgelegt)
    static double monatsbudget = 0;

    // Feature 18: Budget pro Kategorie, gleicher Index wie kategorien (0 = kein Budget festgelegt)
    static double[] kategorieBudgets = new double[kategorien.length];

    // Feature 12: Sparziele werden ebenfalls in einem Array gespeichert
    static final int MAX_SPARZIELE = 20;
    static Sparziel[] sparziele = new Sparziel[MAX_SPARZIELE];
    static int anzahlSparziele = 0;

    // Feature 13: Auswahl an Symbolen für Sparziele
    static String[] zielSymbole = {"🚗", "👗", "🌴", "🏠", "💻", "🎁"};
    static String[] zielSymbolNamen = {"Auto", "Kleidung", "Urlaub", "Wohnung", "Technik", "Sonstiges"};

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
                monatsbudgetFestlegen();
            } else if (auswahl.equals("8")) {
                budgetverbrauchAnzeigen();
            } else if (auswahl.equals("9")) {
                sparzieleMenue();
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
        System.out.println("7 - Budget festlegen");
        System.out.println("8 - Budgetverbrauch anzeigen");
        System.out.println("9 - Sparziele verwalten");
        System.out.println("0 - Beenden");
        System.out.print("Deine Auswahl: ");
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

        System.out.println("Gespeichert: " + datum + " | " + farbig(symbolZuKategorie(kategorie) + " " + kategorie, kategorie)
                + " | " + formatiereBetrag(betrag) + " EUR | " + beschreibung);
        System.out.println("Anzahl gespeicherter Ausgaben: " + anzahlAusgaben);

        // Feature 19: Nach dem Speichern prüfen, ob dadurch ein Budget überschritten ist
        warneBeiBudgetUeberschreitung(kategorie, datum);

        // Feature 20: Prüfen, ob im Monat jetzt mehr ausgegeben als eingenommen wurde
        warneBeiMinus(datum);
    }

    // Feature 20: Gibt eine Warnung aus, wenn im Monat der Ausgabe die Ausgaben höher
    // als die Einnahmen sind. Die Ausgabe bleibt trotzdem gespeichert.
    static void warneBeiMinus(String datum) {
        String monat = datum.substring(3); // aus "20.12.2026" wird "12.2026"
        double saldo = summeEinnahmenImMonat(monat) - summeAusgabenImMonat(monat);
        if (saldo < 0) {
            System.out.println(mitFarbe("⚠ Achtung: Im Monat " + monat + " wurde " + formatiereBetrag(-saldo)
                    + " EUR mehr ausgegeben als eingenommen.", ROT));
        }
    }

    // Feature 19: Gibt eine Warnung aus, wenn im Monat der Ausgabe das Kategorie-Budget
    // oder das Gesamtbudget überschritten ist. Die Ausgabe bleibt trotzdem gespeichert.
    static void warneBeiBudgetUeberschreitung(String kategorie, String datum) {
        String monat = datum.substring(3); // aus "05.11.2026" wird "11.2026"
        int index = indexDerKategorie(kategorie);

        if (kategorieBudgets[index] > 0) {
            double ausgegeben = summeKategorieImMonat(kategorie, monat);
            if (ausgegeben > kategorieBudgets[index]) {
                System.out.println(mitFarbe("⚠ Achtung: Budget für " + kategorie + " im Monat " + monat + " um "
                        + formatiereBetrag(ausgegeben - kategorieBudgets[index]) + " EUR überschritten (Budget "
                        + formatiereBetrag(kategorieBudgets[index]) + " EUR, ausgegeben "
                        + formatiereBetrag(ausgegeben) + " EUR).", ROT));
            }
        }

        if (monatsbudget > 0) {
            double ausgegeben = summeAusgabenImMonat(monat);
            if (ausgegeben > monatsbudget) {
                System.out.println(mitFarbe("⚠ Achtung: Gesamtbudget im Monat " + monat + " um "
                        + formatiereBetrag(ausgegeben - monatsbudget) + " EUR überschritten (Budget "
                        + formatiereBetrag(monatsbudget) + " EUR, ausgegeben "
                        + formatiereBetrag(ausgegeben) + " EUR).", ROT));
            }
        }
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
            System.out.println("Keine Ausgaben in der Kategorie " + farbig(symbolZuKategorie(kategorie) + " " + kategorie, kategorie) + ".");
        } else {
            System.out.println(gefunden + " Ausgabe(n), Summe: " + formatiereBetrag(summe) + " EUR");
        }

        // Budget der Kategorie anzeigen (Budgets gelten pro Monat)
        int index = indexDerKategorie(kategorie);
        if (kategorieBudgets[index] > 0) {
            System.out.println("Budget für diese Kategorie: " + formatiereBetrag(kategorieBudgets[index]) + " EUR pro Monat");
        } else {
            System.out.println("Budget für diese Kategorie: nein");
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
            System.out.println(mitFarbe("  Achtung: In diesem Monat wurde mehr ausgegeben als eingenommen!", ROT));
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
        double gesamt = 0;
        for (int i = 0; i < kategorien.length; i++) {
            gesamt += summen[i];
            // Balkenlänge im Verhältnis zur größten Summe (Dreisatz)
            int laenge = (int) Math.round(summen[i] / maximum * MAX_BALKEN);
            // Feature 19: Budget der Kategorie mit anzeigen (Budget: nein / Budget: 60,00 EUR)
            System.out.println("  " + farbig(symbole[i] + " " + String.format("%-13s", kategorien[i]), kategorien[i])
                    + String.format("%10s", formatiereBetrag(summen[i])) + " EUR  "
                    + String.format("%-22s", budgetText(kategorieBudgets[i]))
                    + String.format("%-21s", restText(kategorieBudgets[i], summen[i]))
                    + farbig(balken(laenge), kategorien[i]));
            if (kategorieBudgets[i] > 0 && summen[i] > kategorieBudgets[i]) {
                System.out.println(mitFarbe("     ⚠ Budget um " + formatiereBetrag(summen[i] - kategorieBudgets[i])
                        + " EUR überschritten", ROT));
            }
        }

        // Gesamtsumme mit Gesamtbudget
        System.out.println("  " + String.format("%-16s", "Gesamt") + String.format("%10s", formatiereBetrag(gesamt))
                + " EUR  " + String.format("%-22s", budgetText(monatsbudget)) + restText(monatsbudget, gesamt));
        if (monatsbudget > 0 && gesamt > monatsbudget) {
            System.out.println(mitFarbe("     ⚠ Gesamtbudget um " + formatiereBetrag(gesamt - monatsbudget)
                    + " EUR überschritten", ROT));
        }
    }

    // Text für die Spalte "Rest": wie viel vom Budget noch übrig ist.
    // Ohne Budget steht "Rest: -", bei Überschreitung wird der Rest negativ.
    static String restText(double budget, double ausgegeben) {
        if (budget > 0) {
            return "Rest: " + formatiereBetrag(budget - ausgegeben) + " EUR";
        }
        return "Rest: -";
    }

    // Feature 19: Text für die Budget-Spalte; 0 heißt, dass kein Budget festgelegt ist
    static String budgetText(double budget) {
        if (budget > 0) {
            return "Budget: " + formatiereBetrag(budget) + " EUR";
        }
        return "Budget: nein";
    }

    // Feature 10 und 18: Fragt, ob das Gesamtbudget oder das Budget einer Kategorie festgelegt wird
    static void monatsbudgetFestlegen() {
        System.out.println();
        System.out.println("--- Budget festlegen ---");
        zeigeAktuelleBudgets();
        System.out.println("1 - Gesamtbudget für den Monat");
        System.out.println("2 - Budget für eine Kategorie");
        System.out.println("0 - Abbrechen");

        while (true) {
            System.out.print("Deine Auswahl: ");
            String auswahl = scanner.nextLine().trim();
            if (auswahl.equals("1")) {
                monatsbudget = leseBetrag("Neues Gesamtbudget in EUR: ", false);
                System.out.println("Gesamtbudget gespeichert: " + formatiereBetrag(monatsbudget) + " EUR");
                return;
            } else if (auswahl.equals("2")) {
                kategorieBudgetFestlegen();
                return;
            } else if (auswahl.equals("0")) {
                return;
            }
            System.out.println("Ungültige Auswahl. Bitte 0, 1 oder 2 eingeben.");
        }
    }

    // Feature 18: Budget für eine einzelne Kategorie festlegen (0 entfernt das Budget wieder)
    static void kategorieBudgetFestlegen() {
        String kategorie = leseKategorie();
        int index = indexDerKategorie(kategorie);
        double budget = leseBetrag("Budget für " + kategorie + " in EUR (0 = kein Budget): ", true);
        kategorieBudgets[index] = budget;

        if (budget == 0) {
            System.out.println("Budget für " + farbig(symbole[index] + " " + kategorie, kategorie) + " entfernt.");
        } else {
            System.out.println("Budget für " + farbig(symbole[index] + " " + kategorie, kategorie) + " gespeichert: "
                    + formatiereBetrag(budget) + " EUR");
        }

        // Hinweis, wenn die Kategorie-Budgets zusammen mehr als das Gesamtbudget ergeben
        double summe = 0;
        for (int i = 0; i < kategorieBudgets.length; i++) {
            summe += kategorieBudgets[i];
        }
        if (monatsbudget > 0 && summe > monatsbudget) {
            System.out.println(mitFarbe("Hinweis: Die Kategorie-Budgets ergeben zusammen " + formatiereBetrag(summe)
                    + " EUR und sind damit höher als das Gesamtbudget (" + formatiereBetrag(monatsbudget) + " EUR).", ROT));
        }
    }

    // Zeigt das Gesamtbudget und alle festgelegten Kategorie-Budgets an
    static void zeigeAktuelleBudgets() {
        if (monatsbudget > 0) {
            System.out.println("Gesamtbudget: " + formatiereBetrag(monatsbudget) + " EUR");
        } else {
            System.out.println("Gesamtbudget: noch nicht festgelegt");
        }
        for (int i = 0; i < kategorien.length; i++) {
            if (kategorieBudgets[i] > 0) {
                System.out.println("  " + farbig(symbole[i] + " " + String.format("%-13s", kategorien[i]), kategorien[i])
                        + formatiereBetrag(kategorieBudgets[i]) + " EUR");
            }
        }
    }

    // Prüft, ob mindestens eine Kategorie ein eigenes Budget hat
    static boolean gibtEsKategorieBudgets() {
        for (int i = 0; i < kategorieBudgets.length; i++) {
            if (kategorieBudgets[i] > 0) {
                return true;
            }
        }
        return false;
    }

    // Feature 11 und 18: Zeigt den Verbrauch des Gesamtbudgets und der Kategorie-Budgets für einen Monat
    static void budgetverbrauchAnzeigen() {
        System.out.println();
        System.out.println("--- Budgetverbrauch ---");
        if (monatsbudget == 0 && !gibtEsKategorieBudgets()) {
            System.out.println("Es ist noch kein Budget festgelegt. Bitte zuerst Menüpunkt 7 wählen.");
            return;
        }

        String monat = leseMonat();
        System.out.println("Monat " + monat + ":");

        if (monatsbudget > 0) {
            double ausgegeben = summeAusgabenImMonat(monat);
            System.out.println("Gesamt");
            zeigeBudgetZeile(monatsbudget, ausgegeben);
        }

        if (gibtEsKategorieBudgets()) {
            System.out.println("Pro Kategorie");
            for (int i = 0; i < kategorien.length; i++) {
                if (kategorieBudgets[i] > 0) {
                    System.out.println(farbig(symbole[i] + " " + kategorien[i], kategorien[i]));
                    zeigeBudgetZeile(kategorieBudgets[i], summeKategorieImMonat(kategorien[i], monat));
                }
            }
        }
    }

    // Gibt Budget, ausgegebenen Betrag mit Prozent und Rest bzw. Überschreitung aus (ohne Balken)
    static void zeigeBudgetZeile(double budget, double ausgegeben) {
        double prozent = ausgegeben / budget * 100;
        double rest = budget - ausgegeben;

        System.out.println("  Budget:      " + String.format("%10s", formatiereBetrag(budget)) + " EUR");
        System.out.println("  Ausgegeben:  " + String.format("%10s", formatiereBetrag(ausgegeben)) + " EUR ("
                + String.format("%.1f", prozent) + " %)");
        if (rest >= 0) {
            System.out.println(mitFarbe("  Noch übrig:  " + String.format("%10s", formatiereBetrag(rest)) + " EUR", GRUEN));
        } else {
            System.out.println(mitFarbe("  ACHTUNG: Budget um " + formatiereBetrag(-rest) + " EUR überschritten!", ROT));
        }
    }

    // Summe der Ausgaben einer Kategorie im angegebenen Monat
    static double summeKategorieImMonat(String kategorie, String monat) {
        double summe = 0;
        for (int i = 0; i < anzahlAusgaben; i++) {
            if (ausgaben[i].kategorie().equals(kategorie) && istImMonat(ausgaben[i].datum(), monat)) {
                summe += ausgaben[i].betrag();
            }
        }
        return summe;
    }

    // Feature 12 und 17: Eigener Menübereich für Sparziele.
    // Läuft so lange, bis 0 gewählt wird; dann geht es zurück ins Hauptmenü.
    static void sparzieleMenue() {
        boolean imMenue = true;
        while (imMenue) {
            System.out.println();
            System.out.println("----- Sparziele -----");
            System.out.println("1 - Neues Sparziel anlegen");
            System.out.println("2 - Betrag zu einem Sparziel hinzufügen");
            System.out.println("3 - Gesparten Betrag anpassen");
            System.out.println("4 - Sparfortschritt anzeigen");
            System.out.println("0 - Zurück zum Hauptmenü");
            System.out.print("Deine Auswahl: ");
            String auswahl = scanner.nextLine().trim();

            if (auswahl.equals("1")) {
                sparzielAnlegen();
            } else if (auswahl.equals("2")) {
                sparbetragHinzufuegen();
            } else if (auswahl.equals("3")) {
                gespartenBetragAnpassen();
            } else if (auswahl.equals("4")) {
                sparfortschrittAnzeigen();
            } else if (auswahl.equals("0")) {
                imMenue = false;
            } else {
                System.out.println("Ungültige Auswahl. Bitte eine Zahl von 0 bis 4 eingeben.");
            }
        }
    }

    // Feature 12 und 13: Neues Sparziel mit Name, Symbol, Zielbetrag und bereits gespartem Betrag
    static void sparzielAnlegen() {
        if (anzahlSparziele >= MAX_SPARZIELE) {
            System.out.println("Speicher voll: Es können keine weiteren Sparziele angelegt werden.");
            return;
        }

        System.out.println();
        System.out.println("--- Neues Sparziel ---");
        String name = leseText("Name des Ziels (z. B. Auto): ");
        String symbol = leseZielSymbol();
        double zielbetrag = leseBetrag("Zielbetrag in EUR: ", false);
        double gespart = leseBetrag("Bereits gespart in EUR (0 wenn noch nichts): ", true);

        sparziele[anzahlSparziele] = new Sparziel(name, symbol, zielbetrag, gespart);
        anzahlSparziele++;
        System.out.println("Sparziel angelegt: " + symbol + " " + name + " ("
                + formatiereBetrag(gespart) + " von " + formatiereBetrag(zielbetrag) + " EUR)");
    }

    // Feature 14: Einen weiteren Sparbetrag zu einem Ziel dazurechnen
    static void sparbetragHinzufuegen() {
        int index = leseSparziel();
        if (index == -1) {
            return;
        }
        Sparziel alt = sparziele[index];
        double betrag = leseBetrag("Wie viel EUR möchtest du hinzufügen? ", false);

        // Record ist unveränderlich: neues Objekt mit erhöhtem Betrag erstellen und ersetzen
        sparziele[index] = new Sparziel(alt.name(), alt.symbol(), alt.zielbetrag(), alt.gespart() + betrag);
        zeigeSparziel(sparziele[index]);
    }

    // Feature 14: Den gesparten Betrag direkt auf einen neuen Wert setzen (z. B. nach einer Abhebung)
    static void gespartenBetragAnpassen() {
        int index = leseSparziel();
        if (index == -1) {
            return;
        }
        Sparziel alt = sparziele[index];
        double neu = leseBetrag("Neuer gesparter Betrag in EUR: ", true);

        sparziele[index] = new Sparziel(alt.name(), alt.symbol(), alt.zielbetrag(), neu);
        zeigeSparziel(sparziele[index]);
    }

    // Feature 15 und 16: Fortschritt aller Sparziele mit Prozent und Balken anzeigen
    static void sparfortschrittAnzeigen() {
        System.out.println();
        System.out.println("--- Sparfortschritt ---");
        if (anzahlSparziele == 0) {
            System.out.println("Es wurden noch keine Sparziele angelegt.");
            return;
        }
        for (int i = 0; i < anzahlSparziele; i++) {
            zeigeSparziel(sparziele[i]);
        }
    }

    // Gibt ein Sparziel mit gespartem und fehlendem Betrag, Prozent und Balken aus
    static void zeigeSparziel(Sparziel z) {
        double prozent = z.gespart() / z.zielbetrag() * 100;
        double fehlt = z.zielbetrag() - z.gespart();
        if (fehlt < 0) {
            fehlt = 0;
        }

        System.out.println(z.symbol() + " " + z.name());
        System.out.println("   Gespart: " + formatiereBetrag(z.gespart()) + " von "
                + formatiereBetrag(z.zielbetrag()) + " EUR, es fehlen noch " + formatiereBetrag(fehlt) + " EUR");
        System.out.println("   " + fortschrittsbalken(prozent));
        if (z.gespart() >= z.zielbetrag()) {
            System.out.println(mitFarbe("   ✅ Ziel erreicht!", GRUEN));
        }
    }

    // Zeigt alle Sparziele nummeriert an und liefert den Index des gewählten Ziels.
    // Gibt -1 zurück, wenn es noch keine Sparziele gibt.
    static int leseSparziel() {
        if (anzahlSparziele == 0) {
            System.out.println("Es wurden noch keine Sparziele angelegt.");
            return -1;
        }
        while (true) {
            System.out.println("Sparziele:");
            for (int i = 0; i < anzahlSparziele; i++) {
                System.out.println("  " + (i + 1) + " - " + sparziele[i].symbol() + " " + sparziele[i].name());
            }
            System.out.print("Nummer des Sparziels: ");
            String eingabe = scanner.nextLine().trim();
            for (int i = 0; i < anzahlSparziele; i++) {
                if (eingabe.equals(String.valueOf(i + 1))) {
                    return i;
                }
            }
            System.out.println("Ungültige Nummer. Bitte erneut wählen.");
        }
    }

    // Feature 13: Lässt ein Symbol für das Sparziel auswählen
    static String leseZielSymbol() {
        while (true) {
            System.out.println("Symbole:");
            for (int i = 0; i < zielSymbole.length; i++) {
                System.out.println("  " + (i + 1) + " - " + zielSymbole[i] + " " + zielSymbolNamen[i]);
            }
            System.out.print("Nummer des Symbols: ");
            String eingabe = scanner.nextLine().trim();
            for (int i = 0; i < zielSymbole.length; i++) {
                if (eingabe.equals(String.valueOf(i + 1))) {
                    return zielSymbole[i];
                }
            }
            System.out.println("Ungültige Nummer. Bitte erneut wählen.");
        }
    }

    // Baut einen Fortschrittsbalken mit 20 Feldern, z. B. [#########...........]  45,0 %
    // Über 100 % wird der Balken voll angezeigt, die Prozentzahl bleibt aber echt.
    static String fortschrittsbalken(double prozent) {
        int breite = 20;
        int voll = (int) (prozent / 100 * breite);
        if (voll > breite) {
            voll = breite;
        }
        String leer = "";
        for (int i = voll; i < breite; i++) {
            leer += ".";
        }
        return "[" + balken(voll) + leer + "] " + String.format("%5.1f", prozent) + " %";
    }

    // Feature 6: Färbt einen Text in der Farbe der angegebenen Kategorie
    static String farbig(String text, String kategorie) {
        return mitFarbe(text, farben[indexDerKategorie(kategorie)]);
    }

    // Setzt einen ANSI-Farbcode vor den Text und danach wieder auf Standardfarbe zurück
    static String mitFarbe(String text, String farbcode) {
        if (!FARBEN_AN) {
            return text;
        }
        return farbcode + text + RESET;
    }

    // Gibt eine Ausgabe in einer Zeile aus
    static void zeigeAusgabe(Ausgabe a) {
        // Erst mit Leerzeichen auffüllen, dann färben, damit die Spalten gerade bleiben
        System.out.println("  " + a.datum() + " | "
                + farbig(symbolZuKategorie(a.kategorie()) + " " + String.format("%-12s", a.kategorie()), a.kategorie()) + " | "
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

    // Liest einen Betrag größer als 0 ein (Standardfrage für Buchungen)
    static double leseBetrag() {
        return leseBetrag("Betrag in EUR (z. B. 12,50): ", false);
    }

    // Liest einen Betrag ein; fragt so lange nach, bis die Eingabe gültig ist.
    // nullErlaubt = true heißt: 0 ist auch gültig (z. B. "noch nichts gespart")
    static double leseBetrag(String frage, boolean nullErlaubt) {
        while (true) {
            System.out.print(frage);
            // Komma durch Punkt ersetzen, damit auch "12,50" funktioniert
            String eingabe = scanner.nextLine().trim().replace(",", ".");
            try {
                double betrag = Double.parseDouble(eingabe);
                if (betrag > 0 || (nullErlaubt && betrag == 0)) {
                    return betrag;
                }
                if (nullErlaubt) {
                    System.out.println("Der Betrag darf nicht negativ sein.");
                } else {
                    System.out.println("Der Betrag muss größer als 0 sein.");
                }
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
                System.out.println("  " + (i + 1) + " - " + farbig(symbole[i] + " " + kategorien[i], kategorien[i]));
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
