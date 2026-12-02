public class DaySales 
{
    private int billCount = 0;
    private double totalAmount = 0.0;

    public synchronized int issueBill(double amount) 
    {
        billCount++;
        totalAmount += amount;
        return billCount;
    }

    public synchronized int getBillCount() 
    {
        return billCount;
    }

    public synchronized double getTotal() 
    {
        return totalAmount;
    }
}
    public static void main(String[] args) 
    {
        DaySales daySales = new DaySales();
        System.out.println("Bill count: " + daySales.getBillCount());
        System.out.println("Total amount: " + daySales.getTotal());

        int billCount = daySales.issueBill(100.0);
        System.out.println("Bill count after issue: " + daySales.getBillCount());

        double total = daySales.issueBill(50.0);
        System.out.println("Total after issue: " + daySales.getTotal());
    }
