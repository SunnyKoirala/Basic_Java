package patternII;

public class InvertedandRotatedHalfPyramid {
    public static void main(String[] args)
    {
        Example(5,5);
    }
    public static void Example(int rowCount, int colCount)
    {
        for(int row=0;row<rowCount;row++)
        {
            //spaces
            for(int col=0;col<rowCount-row+1;col++)
            {
                System.out.print(" "+" ");
            }
            //stars
            for(int col=0;col<row+1;col++)
            {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
