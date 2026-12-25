package Project;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StockTradingPlatform {
    private static final Map<String, Double> prices = new LinkedHashMap<>();
    private static final Map<String, Integer> portfolio = new LinkedHashMap<>();
    private static double cash = 10_000.00;

    public static void main(String[] args) {
        prices.put("AAPL", 190.00);
        prices.put("MSFT", 420.00);
        prices.put("GOOG", 175.00);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Stock Trading Simulator ===");
            System.out.println("1. View stock prices");
            System.out.println("2. Buy shares");
            System.out.println("3. Sell shares");
            System.out.println("4. View account");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    showPrices();
                    break;
                case 2:
                    trade(scanner, true);
                    break;
                case 3:
                    trade(scanner, false);
                    break;
                case 4:
                    showAccount();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Choose a number from 1 to 5.");
            }
        }
    }

    private static void showPrices() {
        System.out.println("\nCurrent sample prices:");
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            System.out.printf("%s: $%.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private static void trade(Scanner scanner, boolean buying) {
        System.out.print("Enter stock symbol (AAPL, MSFT, GOOG): ");
        String symbol = scanner.next().toUpperCase();

        if (!prices.containsKey(symbol)) {
            System.out.println("Unknown stock symbol.");
            return;
        }

        System.out.print("Number of shares: ");
        int shares = readInt(scanner);

        if (shares <= 0) {
            System.out.println("Enter a number of shares greater than zero.");
            return;
        }

        double total = prices.get(symbol) * shares;

        if (buying) {
            if (total > cash) {
                System.out.println("Not enough cash for this purchase.");
                return;
            }

            cash -= total;
            portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + shares);
            System.out.printf("Bought %d %s share(s) for $%.2f.%n", shares, symbol, total);
        } else {
            int owned = portfolio.getOrDefault(symbol, 0);

            if (shares > owned) {
                System.out.printf("You own only %d %s share(s).%n", owned, symbol);
                return;
            }

            cash += total;
            int remaining = owned - shares;

            if (remaining == 0) {
                portfolio.remove(symbol);
            } else {
                portfolio.put(symbol, remaining);
            }

            System.out.printf("Sold %d %s share(s) for $%.2f.%n", shares, symbol, total);
        }
    }

    private static void showAccount() {
        System.out.printf("%nCash: $%.2f%n", cash);
        System.out.println("Portfolio:");

        if (portfolio.isEmpty()) {
            System.out.println("  No shares owned.");
            return;
        }

        double portfolioValue = 0;

        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            String symbol = entry.getKey();
            int shares = entry.getValue();
            double value = shares * prices.get(symbol);
            portfolioValue += value;

            System.out.printf("  %s: %d share(s), value $%.2f%n",
                    symbol, shares, value);
        }

        System.out.printf("Portfolio value: $%.2f%n", portfolioValue);
        System.out.printf("Total account value: $%.2f%n", cash + portfolioValue);
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}


