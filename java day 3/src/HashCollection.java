import java.util.HashMap;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class HashCollection {
    public static void main(String[] args){
        //hashmap - stores key-value pair, keys->unique, values->can be duplicate
//        HashMap<String, Integer> votes = new HashMap<String, Integer>();
//        String[] teams = {"TVK", "DMK", "ADMK", "TVK", "DMK"};
//        int[] count = {987, 654, 321, 999, 123};
//        for(int i = 0; i < teams.length; i++){
//            votes.put(teams[i], count[i]);
//        }
//        System.out.println(votes);

        //treemap - stores key-value pair in ascending order
//        TreeMap<Integer, Integer> pincode = new TreeMap<Integer, Integer>();
//        int[] pin = {643217, 641035, 643216, 643217, 641035};
//        int[] count = {6, 7, 8, 9, 10};
//        for(int i = 0; i < pin.length; i++){
//            pincode.put(pin[i], count[i]);
//        }
//        System.out.println(pincode);

        //linkedhashmap - stores key-value pair in the order of insertion
        LinkedHashMap<String, Integer> names = new LinkedHashMap<String, Integer>();
        names.put("Divya", 10);
        names.put("Rosi", 5);
        names.put("Mithuna", 5);
        names.put("Nethra", 5);
        names.put("Divya", 5);
        System.out.println(names);
    }
}
