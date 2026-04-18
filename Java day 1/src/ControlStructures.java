import java.util.Scanner;

public class ControlStructures {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num > 35){
            System.out.println("You are eligible to become CM");
        }
        else if(num < 35 && num > 30){
            System.out.println("Just wait few years");
        }
        else{
            System.out.println("You must grow yar, keep it up");
        }
    }
}
