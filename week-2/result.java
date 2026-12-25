// week 2-b
// to print result of a student 
import java.util.*;
public class result
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Lov mishra  AV.SC.U4CSE26125");
        System.out.println("Enter student name : ");
        String name=sc.nextLine();
        System.out.println("Enter student roll no : ");
        int roll=sc.nextInt();
        System.out.println("Enter student marks in Maths");
        int m=sc.nextInt();
        System.out.println("Enter student marks in Physics");
        int p=sc.nextInt();
        System.out.println("Enter student marks in Chemistry");
        int c=sc.nextInt();
        System.out.println("Student name : "+name);
        System.out.println("Student roll no : "+roll);
        int total=(m+p+c);
        double perc=(total*100)/300;
        System.out.println("Total marks out of 300 : "+total);
        System.out.println("Percentage : "+perc+"%");
        sc.close();
    }
}