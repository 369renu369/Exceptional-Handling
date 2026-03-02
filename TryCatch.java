public class TryCatch {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int c = a / b;  
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Exception handled: Cannot divide by zero");
        } finally {
            System.out.println("Finally block always executes");
        }
    }
}