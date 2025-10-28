import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args) {

        Scanner t = new Scanner(System.in);

        System.out.println("skriv inn et tall:");
        int n = t.nextInt();

        if (n <= 0) {
            System.out.println("feil tall, må være over 0");
        } else {
            int svar = 1;
            for (int i = 1; i <= n; i++) {
                svar = svar * i;
            }
            System.out.println("fakultet av " + n + " er " + svar);
        }
    }
}
