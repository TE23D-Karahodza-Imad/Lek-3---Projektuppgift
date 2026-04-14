import java.util.Scanner;

// Projektuppgift lek 3 - Bankkontohanterare
// Kombinerar: metoder, undantag, villkor och loopar
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 0;
        boolean kör = true;

        System.out.println("=== Bankkontohanterare ===");
        System.out.println("Välkommen! Ditt startsaldo är " + saldo + " kr.\n");

        while (kör) {
            skrivUtMeny();
            System.out.print("Ditt val: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ogiltigt val, ange en siffra.\n");
                sc.next();
                continue;
            }

            int val = sc.nextInt();

            switch (val) {
                case 1: // Sätt in pengar
                    try {
                        System.out.print("Hur mycket vill du sätta in? ");
                        double belopp = läsBelopp(sc);
                        saldo = sättIn(saldo, belopp);
                        System.out.println("Insättning lyckades! Nytt saldo: " + saldo + " kr.\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Fel: " + e.getMessage() + "\n");
                    }
                    break;

                case 2: // Ta ut pengar
                    try {
                        System.out.print("Hur mycket vill du ta ut? ");
                        double belopp = läsBelopp(sc);
                        saldo = taUt(saldo, belopp);
                        System.out.println("Uttag lyckades! Nytt saldo: " + saldo + " kr.\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Fel: " + e.getMessage() + "\n");
                    }
                    break;

                case 3: // Visa saldo
                    System.out.println("Ditt saldo är: " + saldo + " kr.\n");
                    break;

                case 4: // Beräkna ränta
                    try {
                        System.out.print("Ange räntesats i procent: ");
                        double räntesats = läsBelopp(sc);
                        double ränta = beräknaRänta(saldo, räntesats);
                        System.out.println("Ränta (" + räntesats + "%): " + ränta + " kr.");
                        System.out.println("Saldo med ränta: " + (saldo + ränta) + " kr.\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Fel: " + e.getMessage() + "\n");
                    }
                    break;

                case 5: // Avsluta
                    System.out.println("Tack för att du använde bankkontohanteraren! Hej då!");
                    kör = false;
                    break;

                default:
                    System.out.println("Ogiltigt val! Välj 1-5.\n");
            }
        }

        sc.close();
    }

    // Skriver ut menyn
    public static void skrivUtMeny() {
        System.out.println("--- Meny ---");
        System.out.println("1. Sätt in pengar");
        System.out.println("2. Ta ut pengar");
        System.out.println("3. Visa saldo");
        System.out.println("4. Beräkna ränta");
        System.out.println("5. Avsluta");
    }

    // Sätter in ett belopp på kontot - kastar undantag om beloppet är ogiltigt
    public static double sättIn(double saldo, double belopp) {
        if (belopp <= 0) {
            throw new IllegalArgumentException("Insättningsbelopp måste vara positivt!");
        }
        return saldo + belopp;
    }

    // Tar ut ett belopp från kontot - kastar undantag om beloppet är för stort eller ogiltigt
    public static double taUt(double saldo, double belopp) {
        if (belopp <= 0) {
            throw new IllegalArgumentException("Uttagsbelopp måste vara positivt!");
        }
        if (belopp > saldo) {
            throw new IllegalArgumentException("Otillräckligt saldo! Du har bara " + saldo + " kr.");
        }
        return saldo - belopp;
    }

    // Beräknar ränta på saldot
    public static double beräknaRänta(double saldo, double räntesats) {
        if (räntesats < 0) {
            throw new IllegalArgumentException("Räntesats kan inte vara negativ!");
        }
        return saldo * (räntesats / 100);
    }

    // Hjälpmetod: läser ett decimaltal och kastar undantag om inmatningen är ogiltig
    public static double läsBelopp(Scanner sc) {
        if (!sc.hasNextDouble()) {
            sc.next();
            throw new IllegalArgumentException("Ange ett giltigt tal!");
        }
        return sc.nextDouble();
    }
}
