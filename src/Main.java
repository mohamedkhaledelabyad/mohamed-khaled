import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static String[] studentNames = new String[5];
    static int[][] grades = new int[5][3];

    static void enterStudents() {

        for (int i = 0; i < studentNames.length; i++) {

            System.out.print("Enter student " + (i + 1) + " name: ");
            studentNames[i] = input.nextLine();

            for (int j = 0; j < grades[i].length; j++) {

                while (true) {

                    System.out.print("Enter subject " + (j + 1) + " grade: ");
                    int grade = input.nextInt();

                    if (grade >= 0 && grade <= 100) {
                        grades[i][j] = grade;
                        break;
                    } else {
                        System.out.println("Invalid grade.");
                    }
                }
            }

            input.nextLine();
            System.out.println();
        }
    }

    static void showNames() {

        System.out.println("\nStudents:");

        for (int i = 0; i < studentNames.length; i++) {
            System.out.println((i + 1) + ". " + studentNames[i]);
        }
    }

    static void showGrades() {

        for (int i = 0; i < studentNames.length; i++) {

            System.out.print(studentNames[i] + " : ");

            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + " ");
            }

            System.out.println();
        }
    }

    static void searchStudent() {

        System.out.print("Enter student name: ");
        String search = input.nextLine();

        boolean found = false;

        for (int i = 0; i < studentNames.length; i++) {

            if (studentNames[i].equalsIgnoreCase(search)) {

                System.out.println("Student: " + studentNames[i]);

                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void countPassedStudents() {

        int passed = 0;

        for (int i = 0; i < studentNames.length; i++) {

            boolean pass = true;

            for (int j = 0; j < grades[i].length; j++) {

                if (grades[i][j] < 50) {
                    pass = false;
                    break;
                }
            }

            if (pass) {
                passed++;
            }
        }

        System.out.println("Passed students = " + passed);
    }

    static void averageSubjects() {

        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 5; i++) {
                sum += grades[i][j];
            }

            System.out.println("Average Subject " + (j + 1) + " = " + (sum / 5.0));
        }
    }

    static void highestGrade() {

        for (int j = 0; j < 3; j++) {

            int max = grades[0][j];

            for (int i = 1; i < 5; i++) {

                if (grades[i][j] > max) {
                    max = grades[i][j];
                }
            }

            System.out.println("Highest grade in Subject " + (j + 1) + " = " + max);
        }
    }

    static void letterGrades() {

        for (int i = 0; i < 5; i++) {

            System.out.println(studentNames[i]);

            for (int j = 0; j < 3; j++) {

                int g = grades[i][j];

                if (g >= 85)
                    System.out.println("Subject " + (j + 1) + " : A");
                else if (g >= 75)
                    System.out.println("Subject " + (j + 1) + " : B");
                else if (g >= 65)
                    System.out.println("Subject " + (j + 1) + " : C");
                else if (g >= 50)
                    System.out.println("Subject " + (j + 1) + " : D");
                else
                    System.out.println("Subject " + (j + 1) + " : F");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        enterStudents();

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Show All Students names");
            System.out.println("2. Show all Students grades");
            System.out.println("3. Search Student by name");
            System.out.println("4. Count Passed Students");
            System.out.println("5. Average for each subject");
            System.out.println("6. Highest grade in each subject");
            System.out.println("7. Letter grades");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    showNames();
                    break;

                case 2:
                    showGrades();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    countPassedStudents();
                    break;

                case 5:
                    averageSubjects();
                    break;

                case 6:
                    highestGrade();
                    break;

                case 7:
                    letterGrades();
                    break;

                case 0:
                    System.out.println("Good Bye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}