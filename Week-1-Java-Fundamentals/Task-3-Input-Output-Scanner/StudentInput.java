import java.util.Scanner;

public class StudentInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the pending newline.

        System.out.print("Enter college name: ");
        String collegeName = scanner.nextLine();

        System.out.print("Enter branch: ");
        String branch = scanner.nextLine();

        System.out.print("Enter city: ");
        String city = scanner.nextLine();

        System.out.println("\n========== STUDENT PROFILE ==========");
        System.out.println("Full Name : " + fullName);
        System.out.println("Age       : " + age);
        System.out.println("College   : " + collegeName);
        System.out.println("Branch    : " + branch);
        System.out.println("City      : " + city);
        System.out.println("=====================================");

        scanner.close();
    }
}
