import java.util.*;
import java.io.*;

/*
 Simple Stock Trading Platform
 Console Based
*/

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    void updatePrice() {
        price += (Math.random() * 10 - 5); // random fluctuation
        if (price < 1) price = 1;
    }
}

class Transaction {
    String stock;
    int quantity;
    double price;
    String type;

    Transaction(String stock, int quantity, double price, String type) {
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
    }
}

class User {
    double balance = 10000;
    HashMap<String, Integer> portfolio = new HashMap<>();
    ArrayList<Transaction> history = new ArrayList<>();

    void buyStock(Stock s, int qty) {
        double cost = s.price * qty;
        if (balance >= cost) {
            balance -= cost;
            portfolio.put(s.symbol, portfolio.getOrDefault(s.symbol, 0) + qty);
            history.add(new Transaction(s.symbol, qty, s.price, "BUY"));
            System.out.println("Stock Bought!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void sellStock(Stock s, int qty) {
        int owned = portfolio.getOrDefault(s.symbol, 0);
        if (owned >= qty) {
            portfolio.put(s.symbol, owned - qty);
            balance += s.price * qty;
            history.add(new Transaction(s.symbol, qty, s.price, "SELL"));
            System.out.println("Stock Sold!");
        } else {
            System.out.println("Not enough shares!");
        }
    }

    void showPortfolio() {
        System.out.println("\nPortfolio:");
        for (String k : portfolio.keySet()) {
            System.out.println(k + " : " + portfolio.get(k));
        }
        System.out.println("Balance: ₹" + balance);
    }

    void saveToFile() throws Exception {
        FileWriter fw = new FileWriter("portfolio.txt");
        fw.write("Balance:" + balance + "\n");
        for (String k : portfolio.keySet()) {
            fw.write(k + ":" + portfolio.get(k) + "\n");
        }
        fw.close();
    }
}

class Market {
    HashMap<String, Stock> stocks = new HashMap<>();

    Market() {
        stocks.put("AAPL", new Stock("AAPL", 150));
        stocks.put("GOOG", new Stock("GOOG", 2800));
        stocks.put("TSLA", new Stock("TSLA", 800));
    }

    void updateMarket() {
        for (Stock s : stocks.values()) s.updatePrice();
    }

    void displayMarket() {
        System.out.println("\nMarket Prices:");
        for (Stock s : stocks.values()) {
            System.out.println(s.symbol + " : ₹" + String.format("%.2f", s.price));
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Market market = new Market();
        User user = new User();

        while (true) {

            market.updateMarket();
            market.displayMarket();

            System.out.println("\n1 Buy");
            System.out.println("2 Sell");
            System.out.println("3 Portfolio");
            System.out.println("4 Save & Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Stock Symbol: ");
                String sym = sc.next();
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.buyStock(market.stocks.get(sym), q);
            }

            else if (choice == 2) {
                System.out.print("Stock Symbol: ");
                String sym = sc.next();
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.sellStock(market.stocks.get(sym), q);
            }

            else if (choice == 3) {
                user.showPortfolio();
            }

            else if (choice == 4) {
                user.saveToFile();
                System.out.println("Portfolio Saved. Exiting...");
                break;
            }
        }
    }
}
