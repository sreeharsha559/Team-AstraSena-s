import java.util.Scanner;

public class StudentBook{
    static String names[] = new String[100];
    static int marks[] = new int[100];
    static int count = 0;
    public static void Add(Scanner sc){
         if (count >= names.length) {
            System.out.println("Storage Full!");
            return;
        }

        System.out.print("Enter Student Name: ");
        names[count] = sc.next();

        System.out.print("Enter Marks: ");
        marks[count] = sc.nextInt();

        count++;

        System.out.println("Student Added Successfully!");
    }

    public static void viewStudents() {

        if (count == 0) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n----- STUDENT LIST -----");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " +
                    names[i] + " - " + marks[i]);
        }
    }
      public static void deleteStudent(Scanner sc) {

        if (count == 0) {
            System.out.println("No Students Available!");
            return;
        }

        System.out.print("Enter Student Name to Delete: ");
        String studentName = sc.next();

        int index = -1;

        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(studentName)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Student Not Found!");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            names[i] = names[i + 1];
            marks[i] = marks[i + 1];
        }

        count--;

        System.out.println("Student Deleted Successfully!");
    }
public static void generateReport() {

        if (count == 0) {
            System.out.println("No Data Available!");
            return;
        }

        int total = 0;
        int highest = marks[0];
        int lowest = marks[0];

        String topper = names[0];
        String lowStudent = names[0];

        for (int i = 0; i < count; i++) {

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowStudent = names[i];
            }
        }

        double average = (double) total / count;

        System.out.println("\n===== REPORT =====");
        System.out.println("Total Students : " + count);
        System.out.println("Class Average  : " + average);
        System.out.println("Topper         : " + topper + " (" + highest + ")");
        System.out.println("Lowest Scorer  : " + lowStudent + " (" + lowest + ")");
    }
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== TEACHER DASHBOARD =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Add(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent(sc);
                    break;

                case 4:
                    generateReport();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

