import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class StudentSorter {

    // Custom Selection Sort implementation
    public static void selectionSort(ArrayList<Student> list, Comparator<Student> comparator) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(minIdx)) < 0) {
                    minIdx = j;
                }
            }
            // Swap
            Student temp = list.get(minIdx);
            list.set(minIdx, list.get(i));
            list.set(i, temp);
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter details for 10 students:");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nStudent #" + (i + 1));
            
            System.out.print("Enter Roll Number: ");
            while (!scanner.hasNextInt()) { // Basic validation for integers
                System.out.print("Invalid input. Please enter a numeric Roll Number: ");
                scanner.next();
            }
            int roll = scanner.nextInt();
            scanner.nextLine(); // Consume newline left over

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Address: ");
            String address = scanner.nextLine();

            students.add(new Student(roll, name, address));
        }

        // Sorting Logic
        System.out.println("\n--- Choose Sorting Method ---");
        System.out.println("1. Sort by Name");
        System.out.println("2. Sort by Roll Number");
        System.out.print("Selection: ");
        
        int choice = scanner.nextInt();

        if (choice == 1) {
            selectionSort(students, new NameComparator());
            System.out.println("\n--- Sorted by Name ---");
        } else {
            selectionSort(students, new RollNoComparator());
            System.out.println("\n--- Sorted by Roll Number ---");
        }

        // Display results
        for (Student s : students) {
            System.out.println(s);
        }

        scanner.close();
    }
}