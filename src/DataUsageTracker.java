
import java.util.Scanner;

public class DataUsageTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double limit, usage = 0, dailyUsage;

        System.out.print("Enter your data limit (in MB): ");
        limit = sc.nextDouble();

        int day = 1;

        // Loop until usage reaches or exceeds limit
        while (usage < limit) {
            System.out.print("Enter data used on day " + day + " (in MB): ");
            dailyUsage = sc.nextDouble();

            usage += dailyUsage;

            System.out.println("Total usage so far: " + usage + " MB");

            if (usage >= limit) {
                System.out.println("⚠ Data limit reached/exceeded!");
                break;
            }

            day++;
        }

        System.out.println("Tracking stopped.");
        sc.close();
    }
}
