import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Records Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Age: "); int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Course: "); String course = sc.nextLine();
                    System.out.print("Grade: "); String grade = sc.nextLine();
                    dao.addStudent(new Student(0, name, age, course, grade));
                    break;

                case 2:
                    System.out.print("Student ID to update: "); int updateId = sc.nextInt(); sc.nextLine();
                    System.out.print("New Name: "); String newName = sc.nextLine();
                    System.out.print("New Age: "); int newAge = sc.nextInt(); sc.nextLine();
                    System.out.print("New Course: "); String newCourse = sc.nextLine();
                    System.out.print("New Grade: "); String newGrade = sc.nextLine();
                    dao.updateStudent(new Student(updateId, newName, newAge, newCourse, newGrade));
                    break;

                case 3:
                    System.out.print("Student ID to delete: "); int delId = sc.nextInt(); sc.nextLine();
                    dao.deleteStudent(delId);
                    break;

                case 4:
                    List<Student> students = dao.getAllStudents();
                    for (Student s : students) {
                        System.out.println(s.getId() + " | " + s.getName() + " | " + s.getAge() + " | " + s.getCourse() + " | " + s.getGrade());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
