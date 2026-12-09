
import java.util.Scanner;

public class Gradebook {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        int numStudents = 3;
        int numSubjects = 4;


        String[] students = new String[numStudents];

        String[] subjects = {
                "Math",
                "English",
                "Science",
                "Computer Science"
        };


        int[][] grades = new int[numStudents][numSubjects];


        System.out.println("===== STUDENT GRADEBOOK =====");

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter student name " + (i + 1) + ": ");
            students[i] = input.nextLine();
        }


        for (int i = 0; i < numStudents; i++) {

            System.out.println("\nEnter grades for " + students[i]);

            for (int j = 0; j < numSubjects; j++) {

                System.out.print(subjects[j] + ": ");
                grades[i][j] = input.nextInt();


                while (grades[i][j] < 0 || grades[i][j] > 100) {
                    System.out.println("Enter a grade between 0 and 100.");
                    System.out.print(subjects[j] + ": ");
                    grades[i][j] = input.nextInt();
                }
            }
        }


        System.out.println("\n========== GRADEBOOK REPORT ==========");

        System.out.printf("%-15s", "Student");

        for (int j = 0; j < numSubjects; j++) {
            System.out.printf("%-20s", subjects[j]);
        }

        System.out.printf("%-12s%-10s%n", "Average", "Grade");

        for (int i = 0; i < numStudents; i++) {

            int total = 0;

            System.out.printf("%-15s", students[i]);

            for (int j = 0; j < numSubjects; j++) {

                System.out.printf("%-20d", grades[i][j]);

                total += grades[i][j];
            }

            double average = (double) total / numSubjects;

            
            char letterGrade;

            if (average >= 90) {
                letterGrade = 'A';
            } else if (average >= 80) {
                letterGrade = 'B';
            } else if (average >= 70) {
                letterGrade = 'C';
            } else if (average >= 60) {
                letterGrade = 'D';
            } else {
                letterGrade = 'F';
            }

            System.out.printf("%-12.2f%-10c%n",
                    average, letterGrade);
        }

        System.out.println("\nThank you for using Gradebook!");

        input.close();
    }
}
