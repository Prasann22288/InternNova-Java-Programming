public class TypeCastingDemo {
    public static void main(String[] args) {
        int originalInt = 25;
        double widenedValue = originalInt;

        double originalDouble = 25.85;
        int narrowedValue = (int) originalDouble;

        System.out.println("========== TYPE CASTING ==========");
        System.out.println("Implicit casting:");
        System.out.println("Before (int)   : " + originalInt);
        System.out.println("After (double) : " + widenedValue);

        System.out.println("\nExplicit casting:");
        System.out.println("Before (double): " + originalDouble);
        System.out.println("After (int)    : " + narrowedValue);
    }
}
