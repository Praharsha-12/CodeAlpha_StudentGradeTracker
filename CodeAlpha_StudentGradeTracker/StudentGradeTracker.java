import java.util.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int total = 0;

        for(int i = 0; i < n; i++) {

            sc.nextLine();

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();

            total += marks[i];

            if(marks[i] > highest) {
                highest = marks[i];
            }

            if(marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\n===============================");
        System.out.println("       STUDENT REPORT");
        System.out.println("===============================");

        for(int i = 0; i < n; i++) {

            String grade;

            if(marks[i] >= 90)
                grade = "A";
            else if(marks[i] >= 80)
                grade = "B";
            else if(marks[i] >= 70)
                grade = "C";
            else if(marks[i] >= 60)
                grade = "D";
            else
                grade = "F";

            System.out.println(
                "Name: " + names[i] +
                " | Marks: " + marks[i] +
                " | Grade: " + grade
            );
        }

        System.out.println("\nAverage Marks : " + average);
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks  : " + lowest);

        sc.close();
    }
}