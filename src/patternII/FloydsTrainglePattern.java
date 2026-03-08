package patternII;

public class FloydsTrainglePattern {
public static void main(String[] args)
{
    ExampleFloyds(5);
}
    public static void ExampleFloyds(int rowCount)
    {
        int counter=1;
        for(int row=0;row<rowCount;row++)
        {
            for(int col=0;col<row+1;col++)
            {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
}