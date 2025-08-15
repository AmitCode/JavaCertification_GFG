package oops;


public class Problem9 {
}
class Test9 {
    public Test9() {
        System.out.printf("1");
        new Test9(10);
        System.out.printf("5");
    }

    public Test9(int temp) {
        System.out.printf("2");
        new Test9(10, 20);
        System.out.printf("4");
    }

    public Test9(int data, int temp) {
        System.out.printf("3");
    }

}

