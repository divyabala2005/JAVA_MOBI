import java.util.Scanner;

class Operators{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int num1 = sc.nextInt();
    int num2 = sc.nextInt();

    System.out.println("Sum: "+ (num1 + num2));
    System.out.println("\nDiff: "+ (num2 - num1));
    System.out.println("\nProduct: "+(num1 * num2));
    System.out.println("\nDivision: "+(num2 / num1));
    System.out.println("\nModulus: "+ num2 % 3 );
    System.out.println("\nLeft shift: "+ (num1 << 1));
    System.out.println("\nRight shift: "+ (num1>>1));
  }
}