
import java.util.Scanner;

public class OTPDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctOTP = 1234;
        int attempts = 3;

        
        for (int i = 1; i <= attempts; i++) {
            System.out.print("Enter OTP: ");
            int otp = sc.nextInt();

            boolean match = true;

           
            for (int j = 0; j < 1; j++) {
                if (otp != correctOTP) {
                    match = false;
                }
            }

            if (match) {
                System.out.println("OTP Verified");
                break;
            } else {
                System.out.println("Wrong OTP");
            }
        }

        sc.close();
    }
}