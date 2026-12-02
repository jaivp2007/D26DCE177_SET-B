import java.util.*;

public abstract class Counter implements Runnable 
{

    private final String name;
    private final String[] items;
    private final DaySales daySales;
    private int billsMade;
    private int itemsRejected;
    private double amountCollected;

    public Counter(String name, String[] items, DaySales daySales) 
    {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
        this.billsMade = 0;
        this.itemsRejected = 0;
        this.amountCollected = 0;
    }

    public abstract double extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            double price = Menu.price(item) + extraCharge();
            if (price == Double.POSITIVE_INFINITY) {
                itemsRejected++;
                System.out.println(name + " rejected: " + item + " - Price not available");
                continue;
            }
            billsMade++;
            amountCollected += price;
            int billNumber = issueBill(price);
            System.out.printf("B%02d %s %s Rs. %f%n", billNumber, name, item, price);
        }
    }

    private int issueBill(double price) 
    {
        return (int) (Math.random() * 100);
    }
}