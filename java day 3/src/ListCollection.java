import java.util.LinkedList;

public class ListCollection {
    public static void main(String[] args){
//        LinkedList<String> employees = new LinkedList<String>();
//        employees.add("Divya");
//        employees.add("Rosi");
//        employees.add("Mithuna");
//
//        // Use addFirst() to add the item to the beginning
//        employees.addFirst("Nethra");
//        employees.addLast("Anisha");
//        System.out.println(employees);

        LinkedList<Integer> count = new LinkedList<Integer>();
        count.addFirst(0);
        for(int i = 1; i <= 10; i++){
            count.add(i);
        }
        count.addLast(100);
        count.remove(5);
        System.out.println(count);
    }
}
