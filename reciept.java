//2-a
//program for bill division
import java.util.*;
public class reciept
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("LOV MISHRA  AV.SC.U4CSE26125");
        System.out.println("Enter restautrent name : ");
        String name=sc.nextLine();
        System.out.println("Enter total amount : ");
        double amt=sc.nextDouble();
        System.out.println("Enter tip : ");
        int tip=sc.nextInt();
        System.out.println("Enter total person: ");
        int per=sc.nextInt();
        System.out.println(name);
        System.out.println("Total amount : "+amt);
        System.out.println("Tip : "+tip);
        double bill=amt+(amt*tip)/100;
        System.out.println("Total bill : "+bill);
        System.out.println(per+" Owe : "+(bill/per)+" each");
        System.out.println("Thank you");
        sc.close();
    }
}