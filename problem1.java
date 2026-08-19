import java.io.*;

class Student {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int rollNo;
    String name;
    int marks1, marks2, marks3;

    Student() {
        rollNo = 0;
        name = "no name";
        marks1 = marks2 = marks3 = 0;
    }

    void get() throws IOException {

        System.out.print("Enter The Roll No:");
        rollNo = Integer.parseInt(br.readLine());

        System.out.print("Enter The name:");
        name = br.readLine();

        System.out.print("Enter The marks of 1st subject(in the range of 0-100):");
        marks1 = Integer.parseInt(br.readLine());

        if (marks1 < 0 || marks1 > 100) {
            System.out.println("Fail! Invalid marks. Setting marks to 0.");
            marks1 = 0;
        }

        System.out.print("Enter The marks of 2nd subject(in the range of 0-100):");
        marks2 = Integer.parseInt(br.readLine());

        if (marks2 < 0 || marks2 > 100) {
            System.out.println("Fail! Invalid marks. Setting marks to 0.");
            marks2 = 0;
        }

        System.out.print("Enter The marks of 3rd subject(in the range of 0-100):");
        marks3 = Integer.parseInt(br.readLine());

        if (marks3 < 0 || marks3 > 100) {
            System.out.println("Fail! Invalid marks. Setting marks to 0.");
            marks3 = 0;
        }
    }

    void show() {
        int total = marks1 + marks2 + marks3;
        double percentage = total / 3.0;

        System.out.println("Name:" + name);
        System.out.println("Roll No:" + rollNo);
        System.out.println("Total marks:" + total);
        System.out.println("percentage:" + percentage + "%");

        if (percentage >= 90)
            System.out.println("Grade: A+");
        else if (percentage >= 80)
            System.out.println("Grade: A");
        else if (percentage >= 70)
            System.out.println("Grade: B");
        else if (percentage >= 60)
            System.out.println("Grade: C");
        else if (percentage >= 50)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F (FAIL)");
    }
}

public class Main {
    public static void main(String[] args) throws IOException {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.get();
        student2.get();

        student1.show();
        student2.show();
    }
}