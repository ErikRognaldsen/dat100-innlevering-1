import java.util.Scanner;

public class SkatteBeregning {
    static void NettoBeregning() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Skriv inn netto inntekt: ");
        int brutto = scanner.nextInt();

        if (brutto <= 0) {
            System.out.println("Ugyldig input.");
        } else if (brutto <= 217400) {
            System.out.println("Ingen trinnskatt.");
        } else if (brutto <= 306050) {
            System.out.println(String.format("Trinn 1, Skattesats 1.7 %%, skatten blir: %.2f NOK", brutto * 0.017));
        } else if (brutto <= 697150) {
            System.out.println(String.format("Trinn 2, Skattesats 4.0 %%, skatten blir: %.2f NOK", brutto * 0.04));
        } else if (brutto <= 942400) {
            System.out.println(String.format("Trinn 3, Skattesats 13.7 %%, skatten blir: %.2f NOK", brutto * 0.137));
        } else if (brutto <= 1410750) {
            System.out.println(String.format("Trinn 4, Skattesats 16.7 %%, skatten blir: %.2f NOK", brutto * 0.167));
        } else {
            System.out.println(String.format("Trinn 5, Skattesats 17.7 %%, skatten blir: %.2f NOK", brutto * 0.177));
        }
    }
}
