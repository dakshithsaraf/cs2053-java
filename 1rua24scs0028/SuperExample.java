class Student {
    String name;
    double roll_no;

    Student(String name, int roll_no) {
        this.name = name;
        this.roll_no = roll_no;
        System.out.println("Student Constructor Called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll_no);
    }
}

public class SuperExample {
    public static void main(String[] args) {
        Student m = new Student("Daksh", 12);
        m.display();
    }
}
