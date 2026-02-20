import java.util.*;

class Time
{
    int hours, minutes, seconds;

    public void readTime()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        hours = sc.nextInt();

        System.out.print("Enter minutes: ");
        minutes = sc.nextInt();

        System.out.print("Enter seconds: ");
        seconds = sc.nextInt();

        boolean error = false;

        if(hours < 0 || hours > 24)
        {
            error = true;
            System.out.println("Exception occurred: InvalidHourException: hour is not greater than 24");
        }

        if(minutes < 0 || minutes > 60)
        {
            error = true;
            System.out.println("Exception occurred: InvalidMinuteException: minute is not greater than 60");
        }

        if(seconds < 0 || seconds > 60)
        {
            error = true;
            System.out.println("Exception occurred: InvalidSecondException: second is not greater than 60");
        }

        if(!error)
            System.out.println("Correct Time-> " + hours + ":" + minutes + ":" + seconds);
        else
            System.out.println("Caught the exception");
    }
}