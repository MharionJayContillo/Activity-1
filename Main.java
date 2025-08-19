public class Main {
  public static void main(String[] args) {
    
        double a = 10;   // first number
        double b = 5;    // second number
        char op = '+';   // operator (+, -, *, /)
        double result;

        switch (op) {
       //Addition
            case '+':
                result = a + b;
                break;
        //Subtraction       
            case '-':
                result = a - b;
                break;
         //Multiplication       
            case '*':
                result = a * b;
                break;
         //Division       
            case '/':
                result = a / b;
                break;
            default:
                System.out.println("Invalid operator.");
                return;
        }
        //Prints the sum
        System.out.println("Result: " + result);
    }
}