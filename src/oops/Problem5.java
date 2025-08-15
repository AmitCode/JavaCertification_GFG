package oops;

public class Problem5 {
}

class Test5
{
    private static int value = 20;
    public int s = 15;
    public static int temp = 10;
    public static class Nested
    {
        private void display()
        {
            //System.out.println(temp + s + value); Error : java: class Test5 is public, should be declared in a file named Test5.java
        }
    }

    public static void main(String args[])
    {
        Test5.Nested inner = new Test5.Nested();
        inner.display();
    }
}
