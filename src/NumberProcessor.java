class NumberProcessor
{
    public void processInput(int num) throws NegativeNumberException
    {
        if(num < 0)
        {
            throw new NegativeNumberException("number should be positive");
        }
        else
        {
            System.out.println("Double value: " + (num * 2));
        }
    }
}