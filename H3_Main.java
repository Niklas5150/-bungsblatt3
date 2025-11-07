package h3;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H3_Main {
    public static void main(String[] args) {
        int max = 5;        // Fixplätze
        int fix = 2;        // vergebene Fixplätze
        int wartend = 12;   // Warteliste
        boolean istVoll = false;

        System.out.println("Maximale Fixplätze: " + max);
        System.out.println("Bereits vergebene Fixplätze: " + fix);
        System.out.println("Personen auf Warteliste: " + wartend);
        System.out.println();

        int freieFixplaetze = max - fix;


        if (freieFixplaetze > 0 && wartend > 0) {
            // Es gibt sowohl freie Plätze als auch wartende Personen

            if (wartend <= freieFixplaetze) {
                // Alle wartenden Personen bekommen einen Fixplatz
                fix = fix + wartend;
                wartend = 0;
            } else {
                // Nur so viele wie freie Plätze vorhanden sind
                fix = fix + freieFixplaetze;
                wartend = wartend - freieFixplaetze;
            }
        }

        // Setzen von istVoll
        // Die Veranstaltung ist voll, wenn keine Fixplätze mehr frei sind
        if (fix >= max) {
            istVoll = true;
        } else {
            istVoll = false;
        }

        System.out.println("Fixplätze nach Zuweisung: " + fix);
        System.out.println("Personen auf Warteliste: " + wartend);
        System.out.println("Veranstaltung voll: " + istVoll);
        System.out.println();

    }
}