import java.util.Scanner;

public class Karakterskala {
    static char[] karakterer = {'F', 'E', 'D', 'C', 'B', 'A'};
    static int[] poengArr = {0, 40, 50, 60, 80, 90};

    static void Karakterberegning() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Skriv inn antall studenter: ");
        int antall_stud = scanner.nextInt();
        boolean gyldigInput = false;
        int poengsum = 0;

        for (int i = 0; i < antall_stud; i++) {
            while (!gyldigInput) {
                System.out.print("Skriv inn poengsum: ");
                poengsum = scanner.nextInt();

                if (poengsum >= 0 && poengsum <= 100) {
                    gyldigInput = true;
                } else {
                    System.out.println("Ugyldig input!");
                }

            }

            for (int j = poengArr.length - 1; j >= 0; j--) {
                if (poengsum >= poengArr[j]) {
                    System.out.println("Karakter: " + karakterer[j]);
                    break;
                }
            }
            gyldigInput = false;
        }
    }
}