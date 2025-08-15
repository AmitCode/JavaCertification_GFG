package oops;
abstract class Problem3 {
    String color;

    Problem3(String color) {
        this.color = color;
    }

    abstract double getArea();
}

class Square extends Problem3 {
    double side;

    Square(String color, double side) {
        super(color);
        this.side = side;
    }

    double getArea() {
        return side * side;
    }
}
class Test3 {
    public static void main(String[] args) {
        Problem3 s = new Square("Red", 10.0);
        System.out.println(s.getArea());
        System.out.println("Class type: " + s.getClass());
    }
}




