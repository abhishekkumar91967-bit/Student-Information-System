import java.util.Scanner;

public class StudentInformationSystem {

    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" STUDENT INFORMATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private static void addStudent() {

        System.out.print("Student ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        if (!ValidationUtils.isValidAge(age)) {
            System.out.println("Invalid Age!");
            return;
        }

        System.out.print("Grade: ");
        double grade = sc.nextDouble();
        sc.nextLine();

        if (!ValidationUtils.isValidGrade(grade)) {
            System.out.println("Invalid Grade!");
            return;
        }

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        Student student =
                new Student(id, name, age, grade, contact);

        manager.addStudent(student);

        System.out.println("Student Added Successfully!");
    }

    private static void viewStudents() {

        System.out.println("\n-------------------------------------------------------------------");

        System.out.printf("%-10s %-20s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "GRADE", "CONTACT");

        System.out.println("-------------------------------------------------------------------");

        for (Student s : manager.getAllStudents()) {

            System.out.printf("%-10s %-20s %-5d %-10.2f %-15s\n",
                    s.getStudentId(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    s.getContact());
        }
    }

    private static void searchStudent() {

        System.out.print("Enter ID or Name: ");

        String key = sc.nextLine();

        Student s = manager.searchStudent(key);

        if (s != null) {

            System.out.println("\nStudent Found");
            System.out.println("ID: " + s.getStudentId());
            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAge());
            System.out.println("Grade: " + s.getGrade());
            System.out.println("Contact: " + s.getContact());

        } else {
            System.out.println("Student Not Found!");
        }
    }

    private static void updateStudent() {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("New Name: ");
        String name = sc.nextLine();

        System.out.print("New Age: ");
        int age = sc.nextInt();

        System.out.print("New Grade: ");
        double grade = sc.nextDouble();
        sc.nextLine();

        System.out.print("New Contact: ");
        String contact = sc.nextLine();

        if (manager.updateStudent(id, name, age, grade, contact))
            System.out.println("Updated Successfully!");
        else
            System.out.println("Student Not Found!");
    }

    private static void deleteStudent() {

        System.out.print("Enter Student ID: ");

        String id = sc.nextLine();

        if (manager.deleteStudent(id))
            System.out.println("Deleted Successfully!");
        else
            System.out.println("Student Not Found!");
    }
}