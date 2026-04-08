package Lessons.Method;

public class Method11
{
    public static void message(String m,int n)
    {
        for(int i=0; i<n; i++)
            System.out.println(m);
    }
    public static void main(String[]args)
    {
        message("Hello",5);
    }
}