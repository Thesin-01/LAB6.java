import java.util.Scanner;

public class Q1_ArrayException
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[4];   // array size = 4

        try
        {
            System.out.println("Enter 5 numbers:");

            // intentionally taking 5 inputs in size 4 array
            for(int i = 0; i <= 4; i++)
            {
                arr[i] = sc.nextInt();
            }
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Exception in thread \"main\" " + e);
        }
    }
}