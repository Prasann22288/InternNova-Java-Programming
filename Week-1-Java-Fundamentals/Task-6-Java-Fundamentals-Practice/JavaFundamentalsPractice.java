import java.util.Scanner;

public class JavaFundamentalsPractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int intValue = scanner.nextInt();

        System.out.print("Enter a float value: ");
        float floatValue = scanner.nextFloat();

        System.out.print("Enter a double value: ");
        double doubleValue = scanner.nextDouble();

        double intAsDouble = intValue;
        double floatAsDouble = floatValue;

        int doubleAsInt = (int) doubleValue;
        float doubleAsFloat = (float) doubleValue;

        System.out.println("\n========== INPUT VALUES ==========");
        System.out.println("Integer : " + intValue);
        System.out.println("Float   : " + floatValue);
        System.out.println("Double  : " + doubleValue);

        System.out.println("\n========== TYPE CASTING ==========");
        System.out.println("Implicit int -> double   : " + intAsDouble);
        System.out.println("Implicit float -> double : " + floatAsDouble);
        System.out.println("Explicit double -> int   : " + doubleAsInt);
        System.out.println("Explicit double -> float : " + doubleAsFloat);

        scanner.close();
    }
}
