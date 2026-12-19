

import java.util.InputMismatchException;
import java.util.Scanner;


public class Registration {
        Scanner scanner = new Scanner(System.in);

        int stu_id;
        String name;
        int age;
        String[] subjects = new String[5];
        double[] scores = new double[5];
        double total = 0;
        double gpa = 0;
        double mean = 0;
        double avg = 0;
        String grade;
    String[] subjectGrades = new String[5];



    Registration(){}

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                int value = scanner.nextInt();
                scanner.nextLine();

                if (value < 0) {
                    System.out.println("Please enter a non-negative number.");
                    continue;
                }

                return value;
            } catch (InputMismatchException e) {
                System.out.println("Wrong data type detected. Please enter an integer.");
                scanner.nextLine();
            }
        }
    }


    public void stu_info(){

            System.out.print("Enter Name: ");
            name = scanner.nextLine().toUpperCase();

            age = readInt("Enter Age: ");
            stu_id = readInt("Enter ID: ");

            System.out.print("+-------------------------------------------------+\n");
            for (int i =  0; i < 5; i++ ){
                System.out.print("|  Enter Subject "+(i+1)+": ");
                subjects[i] = scanner.nextLine().toUpperCase();
            }



        System.out.print("+-------------------------------------------------+\n");
        System.out.println();
   }

    private double readScore(String subject) {
        while (true) {

            try {
                double value = scanner.nextDouble();
                scanner.nextLine();

                if (value < 0 || value > 100) {
                    System.out.println("Score must be between 0 and 100.");
                    continue;
                }

                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid score. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private String calculateGrade(double score) {
        if (score >= 95) {
            return "A";
        } else if (score >= 90) {
            return "B";
        } else if (score >= 80) {
            return "C";
        } else if (score >= 70) {
            return "D";
        } else if (score >= 65) {
            return "E";
        } else if (score >= 60) {
            return "E-";
        } else {
            return "F";
        }
    }

    public void grading(){

       System.out.print("  \t  Enter the scores of each subject. \n");
       total = 0;

       for (int j = 0; j < 5; j++){
           System.out.printf(" %d. %s Score: ",j+1, subjects[j]);
           scores[j] = readScore(subjects[j]);
           subjectGrades[j] = calculateGrade(scores[j]);
       }

       for (double s:scores){
           total+=s;
       }

       mean = (total/500.0);

       avg = (mean*100.0);

        if (avg >= 95) {
            gpa = 4.0;
            grade = "A";
        } else if (avg >= 90) {
            gpa = 3.5;
            grade = "B";
        } else if (avg >= 80) {
            gpa = 3.2;
            grade = "C";
        } else if (avg >= 70) {
            gpa = 2.5;
            grade = "D";
        } else if (avg >= 65) {
            gpa = 2.0;
            grade = "E";
        } else if (avg >= 60) {
            gpa = 1.5;
            grade = "E-";
        } else {
            gpa = 0.0;
            grade = "F";
        }
        System.out.println();

    }

    public void  showInfo(){

        System.out.print("+------------+------------+-------+\n");
        System.out.printf("| %-10s | %-10s | %-5s |%n",
                "Student ID", "Name", "Age");
        System.out.print("+------------+------------+-------+\n");
        System.out.printf("| %-10d | %-10s | %-5d |%n",
                stu_id, name, age);
        System.out.print("+------------+------------+-------+\n");
        System.out.println();

        System.out.print("+---------+--------------------------------+---------+---------+\n");
        System.out.printf("| %-7s | %-30s | %-7s | %-7s |%n",
                "#", "Subjects", "Scores", "Grade");
        System.out.print("+---------+--------------------------------+---------+---------+\n");

        for (int j = 0; j < subjects.length; j++) {
            System.out.printf("| %-7d | %-30s | %-7.1f | %-7s |%n",
                    j + 1,
                    subjects[j],
                    scores[j],
                    subjectGrades[j]
            );
        }

        System.out.println("+---------+--------------------------------+---------+---------+");
        System.out.println();

        System.out.print("+--------------------------------------------------------------------------+\n");

        System.out.println("|\tTotal scores: "+total);
        System.out.printf("|\tAvg. Score: %.1f",avg);
        System.out.println();
        System.out.println("|\tGPA: "+gpa);
        System.out.println("|\tOverall Grade: " + grade);


    }

}
