import java.util.Scanner;
public class ErrorHandling{
    static void checkValid(int age) throws ArithmeticException{
        if(age >= 18){
            System.out.println("Eligible to vote");
        }
        else{
            throw new ArithmeticException("Not eligible to vote");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        try{
//            System.out.print("Enter Amount: ");
//            int amount = sc.nextInt();
//            System.out.print("Enter the no. of peoples: ");
//            int count = sc.nextInt();
//            int split = amount / count;
//            System.out.println("Amount for per person: " + split);
//        }
//        catch(ArithmeticException e){
//            System.out.println("Cannot divide amount by zero");
//        }
//        catch(Exception e){
//            System.out.println("Invalid input. Please enter only numbers");
//        }

        //throw and throws
        try{
            checkValid(13);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}