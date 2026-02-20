public class Q5_CheckArgument
{
    public static void main(String[] args)
    {
        try
        {
            if(args.length < 4)
                throw new CheckArgument("Exception occurred - CheckArgument");

            int sum = 0;

            for(int i = 0; i < 4; i++)
            {
                int num = Integer.parseInt(args[i]);
                sum += num * num;
            }

            System.out.println(sum);
        }
        catch(CheckArgument e)
        {
            System.out.println(e.getMessage());
        }
        catch(NumberFormatException e)
        {
            System.out.println("Enter only integers");
        }
    }
}