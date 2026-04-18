import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<String>();
        employees.add("Divya");
        employees.add("Rosi");
        employees.add("Mithuna");
        employees.add("Nethra");
        System.out.println("First employee: " + employees.get(0));
        System.out.println(employees);
        System.out.println("Size: " + employees.size());
        employees.remove("Divya");
        System.out.println("Divya removed: " + employees);
        System.out.println("New size: " + employees.size());
        System.out.println("First employee: " + employees.get(0));
    }
}