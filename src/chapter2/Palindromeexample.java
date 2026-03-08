package chapter2;

public class Palindromeexample {
    public static void main(String[] args)
    {
        int rev=0;
        int num=121;
        int original_num=num;
        while(num>0)
        {
            int last_digit=num%10;
            rev=rev*10+last_digit;
            num=num/10;
        }
        if(rev==original_num)
        {
            System.out.println("The number is palindrome");
        }
        else
        {
            System.out.println("The number is not palindrome");
        }
    }

}
