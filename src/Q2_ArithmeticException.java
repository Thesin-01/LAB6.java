import java.util.Scanner;

public class Q2_ArithmeticException
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a, b, result;

        try
        {
            System.out.print("Enter numerator: ");
            a = sc.nextInt();

            System.out.print("Enter denominator: ");
            b = sc.nextInt();

            result = a / b;
            System.out.println("Result = " + result);
        }
        catch(ArithmeticException e)
        {
            System.out.println("ArithmeticException caught by try-catch-finally block");
        }
        finally
        {
            System.out.println("Finally block executed");
        }
    }
}