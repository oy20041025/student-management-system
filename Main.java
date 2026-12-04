import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GradeManager manager = new GradeManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student Score");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Average Score");
            System.out.println("0. Exit Program");
            System.out.print("Please input your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Input student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Input student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Input student score: ");
                    int score = scanner.nextInt();
                    scanner.nextLine();
                    manager.addStudent(new Student(id, name, score));
                    System.out.println("Add student success!");
                    break;
                case 2:
                    List<Student> list = manager.getAllStudents();
                    if (list.isEmpty()) {
                        System.out.println("No student data.");
                    } else {
                        for (Student s : list) {
                            System.out.println(s);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Input student ID to search: ");
                    String searchId = scanner.nextLine();
                    Optional<Student> res = manager.findStudentById(searchId);
                    if (res.isPresent()) {
                        System.out.println("Found: " + res.get());
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 4:
                    System.out.print("Input student ID to update: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Input new score: ");
                    int newScore = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.updateScore(updateId, newScore)) {
                        System.out.println("Update success!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 5:
                    System.out.print("Input student ID to delete: ");
                    String delId = scanner.nextLine();
                    if (manager.deleteStudent(delId)) {
                        System.out.println("Delete success!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 6:
                    double avg = manager.getAverageScore();
                    System.out.printf("Average score: %.2f\n", avg);
                    break;
                case 0:
                    running = false;
                    System.out.println("Program exit.");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();
    }
}