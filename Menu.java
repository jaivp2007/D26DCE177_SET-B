public final class Menu
{
    private Menu() {}

    public static int getPrice(String item) throws ItemUnavailableException 
    {
        switch (item) 
        {
            case "Pizza":
                return 300;
            case "Pasta":
                return 250;
            case "Soup":
                return 150;
            default:
                return 0;
        }
    }
}

public class ItemUnavailableException extends Exception 
{
    public ItemUnavailableException(String message) 
    {
        super(message);
    }
}

public static void main(String[] args) 
{
    try 
    {
        System.out.println(Menu.getPrice("Pizza"));
        System.out.println(Menu.getPrice("Pasta"));   
        System.out.println(Menu.getPrice("Soup"));    
        System.out.println(Menu.getPrice("Burger"));  
    }
    catch (ItemUnavailableException e) 
    {
        System.out.println(e.getMessage());
    }
}
