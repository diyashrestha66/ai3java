package week3;


/**
 * Write a description of class day here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class day
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total days");
        int totaldays = sc.nextInt();

        int year = totaldays / 365;
        int remainingdays = totaldays 365;

        int month = remainingdays / 60;
        int days = remainingdays % 60;

        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + seconds);

        sc.close();
}
}