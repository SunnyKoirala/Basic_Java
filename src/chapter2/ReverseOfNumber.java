package chapter2;

public class ReverseOfNumber {
    public static void main(String args[])
    {
        int num=10899;
        int rev=0;
        while(num>0)
        {
            int last_digit=num%10;
            rev=rev*10+last_digit;
            num/=10;
        }
        System.out.println("The reverse of the number is :"+rev);
    }
}
