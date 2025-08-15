package oops;

public class Problem2 {
    int a, b;

    Problem2()
    {
        a = 10;
        b = 20;
    }

    public void print()
    {
        System.out.println ("a = " + a + " b = " + b);
    }
}
class Test
{

    public static void main(String args[])
    {
        Problem2 obj1 = new Problem2();
        Problem2 obj2 = obj1;

        obj1.a += 1;
        obj1.b += 1;

        System.out.println ("values of obj1 : ");
        obj1.print();
        System.out.println ("values of obj2 : ");
        obj2.print();

    }
}