import java.util.Scanner;

public class Fakultet {
    static void BeregneFakultet(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Skriv inn heltall for å beregne fakultet: ");
        int heltall = scanner.nextInt();
        int resultat = 1;

        for (int i = 0; i < heltall; i++) {
            resultat *= i+1;
        }
        System.out.print("Fakultet av " +  heltall + " er: " + resultat);
    }
}
