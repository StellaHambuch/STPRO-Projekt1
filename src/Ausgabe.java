// Ein Record speichert die Daten einer einzelnen Ausgabe.
// Die Werte werden einmal beim Erstellen festgelegt und danach nur noch gelesen.
public record Ausgabe(double betrag, String kategorie, String datum, String beschreibung) {
}
