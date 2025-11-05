// File: BCAStudentDemo.java

class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class BCAStudent extends Student {
    int semester;

    BCAStudent(String name, int rollNo, int semester) {
        super(name, rollNo);
        this.semester = semester;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Semester: " + semester);
    }
}

public class BCAStudentDemo {
    public static void main(String[] args) {
        BCAStudent[] students = new BCAStudent[3];
        students[0] = new BCAStudent("Priyansh Sharma", 101, 5);
        students[1] = new BCAStudent("Neha Gupta", 102, 5);
        students[2] = new BCAStudent("Akash Singh", 103, 6);

        for (BCAStudent s : students) {
            s.display();
        }

        // Exception Handling Example
        try {
            int number = Integer.parseInt("not_a_number"); // Will cause NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Exception caught: " + e);
        }

        // Mandatory: use your own name in a variable
        String priyanshData = "Demo by Priyansh Sharma";
        System.out.println(priyanshData);
    }
}
