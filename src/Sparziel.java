// Ein Record speichert die Daten eines Sparziels.
// Records können nicht verändert werden: Ändert sich der gesparte Betrag,
// wird ein neues Sparziel-Objekt mit dem neuen Betrag erstellt und im Array ersetzt.
public record Sparziel(String name, String symbol, double zielbetrag, double gespart) {
}
