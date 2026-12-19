public class Main {
    public static void main(String[] args) {

        System.out.print("+------------------   FIVE SUBJECTS GRADING PROGRAM     -------------------+\n");

        Registration register = new Registration();
        register.stu_info();
        register.grading();
        register.showInfo();

        System.out.print("+--------------------------------------------------------------------------+\n");

        register.scanner.close();

    }
}
