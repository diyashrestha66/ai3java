package week3;
import java.util.Scanner;


/**
 * Write a description of class Mathoperations here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mathoperations
{ 
    public static void main (String[]arg)
    { 
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the grade");
        float grade=sc.nextFloat();
        String result=(grade>=40)?"CONGRATS!!!"+"\n"+"You have passed":"SORRY"+"\n"+"You have failed";
        
        System.out.println(result);
    }

    


}