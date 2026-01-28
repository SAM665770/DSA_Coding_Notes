public class Constructor {
    public static void main(String args[]) {
        Student s1 = new Student();
        s1.name = "samridh";
        s1.rollno = 95;
        s1.marks[0] = 100;
        s1.marks[1] = 80;
        s1.marks[2] = 60;

        Student s2 = new Student(s1); // copy
        s1.marks[2] = 99;
        for (int i = 0; i < s2.marks.length; i++) {
            System.out.println(s2.marks[i]);
        }
    }
}

class Student {
    String name;
    int rollno;
    int marks[];

    Student() {
        marks = new int[3];
        System.out.println("contructor called...");
    }

    // shallow copy constructor

    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.rollno = s1.rollno;
        this.marks = s1.marks;
    }

    // deep copy contructor
    // Student(Student s1) {
    // marks = new int[3];
    // this.name = s1.name;
    // this.rollno = s1.rollno;
    // for(int i=0;i<marks.length;i++){
    // this.marks[i] = s1.marks[i];
    // }
    // }
}