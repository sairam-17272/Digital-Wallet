import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Scanner;

public class DigitalWallet {
    private BigDecimal balance = BigDecimal.ZERO.setScale(2);
    private final ArrayList<String> history = new ArrayList<>();

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
        history.add("Added Rs. " + amount);
        System.out.println("Money added successfully.");
    }

    public void sendMoney(String recipient, BigDecimal amount) {
        if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance = balance.subtract(amount);
        history.add("Sent Rs. " + amount + " to " + recipient);
        System.out.println("Simulated transfer successful.");
    }

    public void showBalance() {
        System.out.println("Balance: Rs. " + balance);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String transaction : history) {
                System.out.println(transaction);
            }
        }
    }

    private static BigDecimal readAmount(Scanner sc) {
        System.out.print("Enter amount: Rs. ");
        try {
            BigDecimal amount = new BigDecimal(sc.nextLine().trim())
                    .setScale(2, RoundingMode.UNNECESSARY);
            if (amount.signum() > 0) {
                return amount;
            }
        } catch (NumberFormatException | ArithmeticException ex) {
            // Invalid amount or more than two decimal places.
        }
        System.out.println("Enter a positive amount with up to two decimal places.");
        return null;
    }

    public static void main(String[] args) {
        DigitalWallet wallet = new DigitalWallet();
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Welcome to Digital Wallet (Demo)");
            while (true) {
                System.out.println("\n1. Check balance\n2. Add money\n3. Send money"
                        + "\n4. Transaction history\n5. Exit");
                System.out.print("Choose an option: ");
                if (!sc.hasNextLine()) break;
                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1":
                        wallet.showBalance();
                        break;
                    case "2":
                        BigDecimal deposit = readAmount(sc);
                        if (deposit != null) wallet.deposit(deposit);
                        break;
                    case "3":
                        System.out.print("Enter recipient name: ");
                        String recipient = sc.nextLine().trim();
                        if (recipient.isEmpty()) {
                            System.out.println("Recipient name is required.");
                            break;
                        }
                        BigDecimal amount = readAmount(sc);
                        if (amount != null) wallet.sendMoney(recipient, amount);
                        break;
                    case "4":
                        wallet.showHistory();
                        break;
                    case "5":
                        System.out.println("Thank you!");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            }
        }
    }
}
