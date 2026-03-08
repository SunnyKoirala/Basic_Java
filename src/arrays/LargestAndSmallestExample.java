package arrays;

public class LargestAndSmallestExample {
    public static void main(String[] args)
    {
        int[] numbers={1,4,5,2,3,6};
        int largest=largestAndSmallest(numbers);
        System.out.println("The largest number in the array is: "+largest);

    }

    public static int largestAndSmallest(int[] numbers)
    {
      int largest=Integer.MIN_VALUE;
      int smallest=Integer.MAX_VALUE;
      for(int i=0;i<numbers.length;i++)
      {
          if(numbers[i]>largest)
          {
              largest=numbers[i];
          }
      }
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]<smallest)
            {
                smallest=numbers[i];
            }
        }
        System.out.println("The smallest numbers in the array is: "+smallest);
      return largest;
    }
}
