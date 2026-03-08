package patternbasics;
public class HalfpyramidPattern {
    public static void main(String[] args)
    {
        for(int row=0;row<4;row++)
        {
            for(int col=0;col<row+1;col++)
            {
                System.out.print(col+1+" ");
            }
            System.out.println();
        }
    }
}
