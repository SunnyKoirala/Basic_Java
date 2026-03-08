package arrays;

public class CallbyReference {

    public static void update(int[] marks)
    {
        for(int i=0;i<marks.length;i++)
        {
            marks[i]=marks[i]+1;
        }


    }
    public static void main(String[] args)
    {
        int[] marks={40,50,60};
        update(marks);
        System.out.println("The updated marks is: ");
        for(int i=0;i<marks.length;i++)
        {
            System.out.println(marks[i]);
        }
    }
}
