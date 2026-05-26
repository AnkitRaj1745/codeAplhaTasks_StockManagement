import java.util.ArrayList;

public class User {

    private String name;
    private double balance;

    private Portfolio portfolio;

    private ArrayList<Transaction> transactions;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
        this.transactions = new ArrayList<>();
    }

    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (balance >= totalCost) {

            balance -= totalCost;

            portfolio.buyStock(stock.getSymbol(), quantity);

            transactions.add(new Transaction(
                    "BUY",
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice()
            ));

            System.out.println("Stock Purchased Successfully!");

        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {

        portfolio.sellStock(stock.getSymbol(), quantity);

        balance += stock.getPrice() * quantity;

        transactions.add(new Transaction(
                "SELL",
                stock.getSymbol(),
                quantity,
                stock.getPrice()
        ));

        System.out.println("Stock Sold Successfully!");
    }

    public void displayUserDetails() {

        System.out.println("\nUser: " + name);

        System.out.println("Balance: $" + balance);

        portfolio.displayPortfolio();

        System.out.println("\nTransaction History:");

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }
}