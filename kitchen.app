import kitchen.model.*;

public class Main {
    public static void main(String[] args) {
        DaySales daySales = new DaySales();

        String[] dineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        DineInCounter dineInCounter = new DineInCounter("Dine-in", dineInItems, daySales);
        OnlineCounter onlineCounter = new OnlineCounter("Online", onlineItems, daySales);

        Thread dineInThread = new Thread(dineInCounter);
        Thread onlineThread = new Thread(onlineCounter);

        dineInThread.setName("Dine-in");
        onlineThread.setName("Online");

        try {
            dineInThread.start();
            onlineThread.start();
            dineInThread.join();
            onlineThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.printf("---- Day summary ----%n");
        System.out.printf("%s: %d bill(s), %d rejected, Rs. %.2f%n", dineInCounter.getName(), 
dineInCounter.getBills(), dineInCounter.getRejected(), dineInCounter.getAmount());
        System.out.printf("%s: %d bill(s), %d rejected, Rs. %.2f%n", onlineCounter.getName(), 
onlineCounter.getBills(), onlineCounter.getRejected(), onlineCounter.getAmount());
        System.out.printf("Total bills: %d%n", daySales.getBillCount());
        System.out.printf("Rejected: %d%n", dineInCounter.getRejected() + onlineCounter.getRejected());
        System.out.printf("Day total: Rs. %.2f%n", daySales.getTotal());
    }
}