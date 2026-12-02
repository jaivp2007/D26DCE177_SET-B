public class ItemUnavailableException extends Exception
{
    ItemUnavailableException(String item_name)
    {
        System.out.println(item_name+" is not on the menu.");
    }

    public static void main(String[] args)
    {
        try{
            ItemUnavailableException i = new ItemUnavailableException("Sushi");
            System.out.println(i);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
