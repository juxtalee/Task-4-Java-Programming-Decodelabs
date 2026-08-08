import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Predefined exchange rates
        double usdToPkr = 280.0;
        double eurToPkr = 305.0;
        double gbpToPkr = 355.0;

        System.out.println("===== CURRENCY CONVERTER =====");
        System.out.println("1. USD - US Dollar");
        System.out.println("2. EUR - Euro");
        System.out.println("3. GBP - British Pound");
        System.out.println("4. PKR - Pakistani Rupee");

        System.out.print("\nSelect Base Currency: ");
        int base = sc.nextInt();

        System.out.print("Select Target Currency: ");
        int target = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount!");
        }
        else if (base < 1 || base > 4 || target < 1 || target > 4) {
            System.out.println("Invalid currency selection!");
        }
        else {

            // First convert base currency to PKR
            double amountInPkr;

            if (base == 1) {
                amountInPkr = amount * usdToPkr;
            }
            else if (base == 2) {
                amountInPkr = amount * eurToPkr;
            }
            else if (base == 3) {
                amountInPkr = amount * gbpToPkr;
            }
            else {
                amountInPkr = amount;
            }

            // Then convert PKR to target currency
            double result;

            if (target == 1) {
                result = amountInPkr / usdToPkr;
            }
            else if (target == 2) {
                result = amountInPkr / eurToPkr;
            }
            else if (target == 3) {
                result = amountInPkr / gbpToPkr;
            }
            else {
                result = amountInPkr;
            }

            System.out.println("\n===== RESULT =====");
            System.out.println("Converted Amount: " + result);
        }

        sc.close();
    }
}