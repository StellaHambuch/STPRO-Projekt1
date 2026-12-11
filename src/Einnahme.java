// Ein Record speichert die Daten einer einzelnen Einnahme.
// Eine Einnahme hat (anders als eine Ausgabe) keine Kategorie.
public record Einnahme(double betrag, String datum, String beschreibung) {
}
