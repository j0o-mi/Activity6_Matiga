import java.util.Scanner;

public class Activity6_Matiga {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*
        Problem Scenario:
        You are creating a program to store and display the scores of 5 students in a quiz. The program should:
        1. Store all scores in an array.
        2. Calculate the total score and average score.
        3. Display all scores entered.
        4. Display the highest score among all students.
         */

        int studentCount = 5;
        double[] grades = new double[studentCount];
        double totalGrade = 0;
        double highestGrade = 0;
        double averageGrade = 0;

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Enter Student Grade: ");
            grades[i] = sc.nextDouble();

            totalGrade += grades[i];                                // Add to total

            averageGrade = totalGrade / studentCount;

            if (grades[i] > highestGrade) {                         // Check for highest
                highestGrade = grades[i];
            }
        }

            System.out.println("\n--- Grade Report ---");
            System.out.print("Scores entered: ");
            for (int i = 0; i < studentCount; i++) {
                System.out.print(grades[i]);
                if (i < studentCount - 1) {
                    System.out.print(", ");
                }
            }


            System.out.printf("\nTotal Score: %.2f" , totalGrade);
            System.out.printf("\nAverage Score: %.2f" , averageGrade);
            System.out.printf("\nHighest Score: %.2f" , highestGrade);

            sc.close();
        }
    }