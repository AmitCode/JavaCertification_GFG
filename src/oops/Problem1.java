package oops;

public class Problem1 {
    private int marks;

    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks should be between 0 and 100");
        }
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }
}

class Main {
    public static void main(String[] args) {
        Problem1 p1 = new Problem1();
        p1.setMarks(85);
        System.out.println(p1.getMarks());
    }
}
