import java.util.*;

class Counter 
{
    private String name;
    private int billsIssued;
    private int totalAmount;
    private DaySales daySales;

    public Counter(String name) 
    {
        this.name = name;
        this.billsIssued = 0;
        this.totalAmount = 0;
        this.daySales = new DaySales();
    }

    public synchronized int issueBill(double amount) 
    {
        billsIssued++;
        totalAmount += amount;
        daySales.issueBill(amount);
        return billsIssued;
    }

    public synchronized int getBillCount() 
    {
        return billsIssued;
    }

    public synchronized double getTotal() 
    {
        return totalAmount;
    }

    public String getName() 
    {
        return name;
    }
}

class DaySales 
{
    private static int billCount = 0;
    private static double totalAmount = 0.0;

    public synchronized int issueBill(double amount) 
    {
        billCount++;
        totalAmount += amount;
        return billCount;
    }

    public synchronized static int getBillCount() 
    {
        return billCount;
    }

    public synchronized static double getTotal() 
    {
        return totalAmount;
    }
}

public class Main 
{
    public static void main(String[] args) throws InterruptedException 
    {
        Counter dineIn = new Counter("Dine-in");
        Counter online = new Counter("Online");

        Thread dineInThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) 
            {
                dineIn.issueBill(10.0);
            }
        });
        dineInThread.setName("Dine-in Counter");

        Thread onlineThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                online.issueBill(10.0);
            }
        });
        onlineThread.setName("Online Counter");

        dineInThread.start();
        onlineThread.start();

        dineInThread.join();
        onlineThread.join();

        System.out.println("Dine-in Counter Summary:");
        System.out.println("Bill count: " + dineIn.getBillCount());
        System.out.println("Total amount: " + dineIn.getTotal());
        System.out.println();

        System.out.println("Online Counter Summary:");
        System.out.println("Bill count: " + online.getBillCount());
        System.out.println("Total amount: " + online.getTotal());
        System.out.println();

        System.out.println("Day Sales Summary:");
        System.out.println("Total bills issued: " + DaySales.getBillCount());
        System.out.println("Total rejected: " + (dineIn.getBillCount() + online.getBillCount()));
        System.out.println("Day total: " + DaySales.getTotal());
    }
}