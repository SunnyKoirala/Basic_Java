package Exception_And_Error;

public class WithoutExceptionHandling {
    public static void main(String[] args)
    {
        int a=10;
        int b=0;
        int div=a/b;
        System.out.println(div);
    }
}

//the above code will not run because it will throw an
//exception which is called as Arithmetic Exception
