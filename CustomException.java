class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}

public class CustomException {

    static void checkNumber(int num) throws MyException {
        if (num < 0) {
            throw new MyException("Number should not be negative");
        } else {
            System.out.println("Valid Number");
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);  
        } catch (MyException e) {
            System.out.println("Custom Exception handled: " + e.getMessage());
        }
    }
}