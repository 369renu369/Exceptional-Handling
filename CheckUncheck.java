import java.io.*;

public class CheckUncheck {

    static void checkedExample() throws IOException {
        FileReader file = new FileReader("test.txt");  
        file.close();
    }

    static void uncheckedExample() {
        int a = 10;
        int b = 0;
        int c = a / b;   
        System.out.println(c);
    }

    public static void main(String[] args) {

        try {
            checkedExample();
        } catch (IOException e) {
            System.out.println("Checked Exception handled: " + e);
        }
        
        try {
            uncheckedExample();
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception handled: " + e);
        }
    }
}