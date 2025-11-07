package h2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H2_Main {
    public static void main(String[] args) {
        int jahr = 2024;
        boolean schalt = false;


        if (jahr % 400 == 0) {
            // Durch 400 teilbar -> Schaltjahr
            schalt = true;
        } else if (jahr % 100 == 0) {
            // Durch 100 teilbar (aber nicht durch 400) -> KEIN Schaltjahr
            schalt = false;
        } else if (jahr % 4 == 0) {
            // Durch 4 teilbar (aber nicht durch 100) -> Schaltjahr
            schalt = true;
        } else {
            // Nicht durch 4 teilbar -> KEIN Schaltjahr
            schalt = false;
        }

        System.out.println("=== Ergebnis ===");
        System.out.println("Schaltjahr: " + schalt);

        if (schalt) {
            System.out.println("Das Jahr " + jahr + " ist ein Schaltjahr.");
        } else {
            System.out.println("Das Jahr " + jahr + " ist kein Schaltjahr.");
        }

    }
    }
