import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    // Inner Student class
    static class Student {
        private int id;
        private String name;
        private int age;

        public Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Age: " + age;
        }
    }

    // Inner Manager class
    static class StudentManager {
        private List<Student> students = new ArrayList<>();

        public void addStudent(Student student) {
            students.add(student);
            System.out.println("✅ Student added.");
        }

        public void viewStudents() {
            if (students.isEmpty()) {
                System.out.println("⚠️ No students available.");
                return;
            }
            for (Student s : students) {
                System.out.println(s);
            }
        }

        public void searchStudent(int id) {
            for (Student s : students) {
                if (s.getId() == id) {
                    System.out.println("🔍 Found: " + s);
                    return;
                }
            }
            System.out.println("❌ Student not found.");
        }

        public void deleteStudent(int id) {
            for (Student s : students) {
                if (s.getId() == id) {
                    students.remove(s);
                    System.out.println("🗑️ Student removed.");
                    return;
                }
            }
            System.out.println("❌ Student not found.");
        }
    }

    // Main method
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 🎓 Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("❗ Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(scanner.nextLine());
                        Student s = new Student(id, name, age);
                        manager.addStudent(s);
                    } catch (Exception e) {
                        System.out.println("❗ Invalid input. Try again.");
                    }
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = Integer.parseInt(scanner.nextLine());
                    manager.searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());
                    manager.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("❗ Invalid option. Try again.");
            }
        }
    }
}
