package arrays;
import java.util.*;
public class InputAndOutputExample {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the arrays");
        int length=sc.nextInt();
        int[] marks=new int[length];
        System.out.println("Enter the marks of Physics, Chemistry and Math");
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();
        marks[3]=sc.nextInt();
        marks[4]=sc.nextInt();


        System.out.println("The marks of Physics is: "+marks[0]+"\n"+"The marks of Chemistry is: "+marks[1]+"\n"+"The marks of Math is: "+marks[2]+"\n"+"And the marks of other subjects are: "+marks[3]+"\n"+marks[4]);
    }
}
