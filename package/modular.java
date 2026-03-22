module collegeinfo {
    exports college.student;
}
📁 Student.java
package college.student;

public class Student {
    public void show() {
        System.out.println("Hello from Student Module");
    }
}
📁 Module 2: app/module-info.java
module app {
    requires collegeinfo;
}
📁 MainApp.java
import college.student.Student;

public class MainApp {
    public static void main(String[] args) {
        Student s = new Student();
        s.show();
    }
}