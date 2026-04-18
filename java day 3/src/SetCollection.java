import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedHashSet;

public class SetCollection {
    public static void main(String[] args){

//        hashset - stores unique elements
//        HashSet<Integer> nums = new HashSet<Integer>();
//        nums.add(1);
//        for(int i = 1; i <= 10; i++){
//            nums.add(i);
//        }
//        nums.add(10);
//        System.out.println(nums);

        //treeset - stores unique elements in ascending order
//        TreeSet<Integer> num = new TreeSet<Integer>();
//        num.add(10);
//        for(int i = 10; i > 0; i--){
//            num.add(i);
//        }
//        System.out.println(num);

        //linkedhashset - stores unique element in the order of insertion
        LinkedHashSet<Integer> nums = new LinkedHashSet<Integer>();
        nums.add(10);
        for(int i = 10; i > 0; i--){
            nums.add(i);
        }
        nums.add(100);
        System.out.println(nums);
    }
}
