package patternII;

public class HollowRectanglePattern {
    public static void main(String[] args)
    {
        hollowExample(5,5);
    }

    public static void hollowExample(int rowCount, int colCount)
    {
        for(int row=0;row<rowCount;row++)
        {
            for(int col=0;col<colCount;col++)
            {
                if(row==0 || row==rowCount-1 || col==0 || col==colCount-1)
                {
                    System.out.print("*"+" ");
                }
                else {
                    System.out.print(" "+" ");
                }
            }
            System.out.println();
        }
    }
}

