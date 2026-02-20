import java.util.Scanner;

public class Q3_UserDefinedException
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        NumberProcessor obj = new NumberProcessor();

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        try
        {
            obj.processInput(n);
        }
        catch(NegativeNumberException e)
        {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: NegativeNumberException: " + e.getMessage());
        }
    }
}