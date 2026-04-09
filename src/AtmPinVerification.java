
import java.util.Scanner;

public class AtmPinVerification {

    public static void main(String[] args) {

        int correctPin = 1234;
        int attempts = 3;

        Scanner sc = new Scanner(System.in);

        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("Access Granted");
                break;
            } else {
                attempts--;
                System.out.println("Invalid PIN");

                if (attempts > 0) {
                    System.out.println("Attempts left: " + attempts);
                } else {
                    System.out.println("Account Blocked");
                }
            }
        }

        sc.close();
    }
}