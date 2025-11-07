package h1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H1_Main {
    public static void main(String[] args) {
        double guthaben = -100.0;
        double monEingang = 200.0;
        int rating = -2;
        boolean warnhinweis = false;
        boolean negativ = false;

        // Ist guthaben < 0, setze negativ auf true, sonst false
        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }

        // Ist guthaben > 0, addiere 3 zum rating
        if (guthaben > 0) {
            rating = rating + 3;
        }

        // Ist guthaben == 0, addiere 2 zum rating
        if (guthaben == 0) {
            rating = rating + 2;
        }

        // Ist guthaben < 0 und |monEingang| >= |guthaben|, addiere 1 zu rating
        if (guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)) {
            rating = rating + 1;
        }

        // Ist guthaben < 0 und |monEingang| < |guthaben|, subtrahiere 1 von rating
        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
            rating = rating - 1;
        }

        // Ist guthaben < 0 und |monEingang| < |guthaben| und rating < 0,
        // setze warnhinweis auf true, sonst false
        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }
        
        System.out.println("Negativ: " + negativ);
        System.out.println("Rating (aktualisiert): " + rating);
        System.out.println("Warnhinweis: " + warnhinweis);
    }
}