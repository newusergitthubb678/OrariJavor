import java.util.Scanner;

public class OrariJavor {

    static final String[] DITET = {
        "Hene", "Marte", "Merkure", "Enjte", "Premte", "Shtune", "Diel"
    };

    static final String[] ORARET = {
        "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00"
    };

    static String[][] krijoOrarin() {
        String[][] orari = new String[ORARET.length][DITET.length];

        for (int r = 0; r < orari.length; r++) {
            for (int k = 0; k < orari[r].length; k++) {
                orari[r][k] = "e lire";
            }
        }

        // indekset: rreshti = ora (0..6), kolona = dita (0..6)
        orari[0][0] = "Mesim";   // Hënë 08:00
        orari[1][0] = "Mesim";   // Hënë 09:00
        orari[4][0] = "Pushim";  // Hënë 12:00
        orari[0][1] = "Mesim";   // Martë 08:00
        orari[6][1] = "Sport";   // Martë 14:00
        orari[2][5] = "Argetim"; // Shtunë 10:00
        orari[2][6] = "Pushim";  // Diel 10:00

        return orari;
    }

    static int gjejIndeksin(String[] lista, String vlera) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].equalsIgnoreCase(vlera.trim())) {
                return i;
            }
        }
        return -1;
    }

    static void shfaqOrarin(String[][] orari) {
        System.out.println("\n  Orari personal javor");
        System.out.printf("%-8s", "Ora");
        for (String dita : DITET) {
            System.out.printf("%-12s", dita);
        }
        System.out.println();

        for (int r = 0; r < ORARET.length; r++) {
            System.out.printf("%-8s", ORARET[r]);
            for (int k = 0; k < DITET.length; k++) {
                System.out.printf("%-12s", orari[r][k]);
            }
            System.out.println();
        }
    }

    static void ndryshoOrarin(String[][] orari, Scanner lexues) {
        System.out.print("Dita: ");
        int k = gjejIndeksin(DITET, lexues.nextLine());

        System.out.print("Ora (p.sh. 08:00): ");
        int r = gjejIndeksin(ORARET, lexues.nextLine());

        if (r == -1 || k == -1) {
            System.out.println("Ditë ose orë e pavlefshme.");
            return;
        }

        System.out.print("Aktiviteti (bosh = e lire): ");
        String aktiviteti = lexues.nextLine().trim();
        orari[r][k] = aktiviteti.isEmpty() ? "e lire" : aktiviteti;
        System.out.println("Orari u ndryshua.");
    }

    public static void main(String[] args) {
        String[][] orari = krijoOrarin();
        Scanner lexues = new Scanner(System.in);

        while (true) {
            shfaqOrarin(orari);
            System.out.println("\n1. Ndrysho aktivitetin\n2. Dil");
            System.out.print("Zgjidh: ");
            String zgjedhja = lexues.nextLine().trim();

            if (zgjedhja.equals("1")) {
                ndryshoOrarin(orari, lexues);
            } else if (zgjedhja.equals("2")) {
                System.out.println("Orari u mbyll.");
                break;
            } else {
                System.out.println("Zgjedhje e pavlefshme.");
            }
        }
        lexues.close();
    }
}
