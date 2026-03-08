package arrays;
import java.util.*;
public class IOWithLoop {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int[] marks=new int[5];
        System.out.println("Enter the marks of the subjects: ");
        //input with loop
        for(int i=0;i<marks.length;i++)
        {
            marks[i]=sc.nextInt();
        }

        //output with loop
        System.out.println("The marks of the subjects are: ");
        for(int i=0;i<marks.length;i++)
        {
            System.out.println(marks[i]);
        }

    }
}
