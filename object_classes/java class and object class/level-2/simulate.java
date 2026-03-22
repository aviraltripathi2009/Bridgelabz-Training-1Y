lass Student {
    String name;
    int rollNumber;
    int marks;

    String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "Fail";
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
    }
}

public class StudentMain {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Aman";
        s.rollNumber = 1;
        s.marks = 85;

        s.display();
    }
}