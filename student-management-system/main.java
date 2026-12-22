
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        studManager manager = new studManager();

        manager.loadFromFile();

        // DISPLAY MENU ONLY ONCE
        System.out.println("\n================================");
        System.out.println("    STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Sort Students");
        System.out.println("7. Display Top Students");
        System.out.println("8. Save Records");
        System.out.println("9. Exit");
        System.out.println("================================");

        // REPEATEDLY ACCEPT CHOICES
        while (true) {

            System.out.print("\nEnter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    student s = new student(id, name, age, dept, marks);

                    manager.addStudent(s);
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    manager.searchStudent(id);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Department: ");
                    dept = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    marks = Double.parseDouble(sc.nextLine());

                    manager.updateStudent(id, name, age, dept, marks);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    manager.deleteStudent(id);
                    break;

                case 6:
                    manager.sortStudents();
                    manager.displayStudents();
                    break;

                case 7:
                    manager.displayTopStudents();
                    break;

                case 8:
                    manager.saveToFile();
                    break;

                case 9:
                    manager.saveToFile();
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
