import java.io.IOException;
import java.io.InterruptedIOException;

//class Child1 implements Runnable{
//    public void run(){
//        for(int i = 0; i < 3; i++) {
//            System.out.println("I'm child 1");
//            try{
//                Thread.sleep(10);
//            }
//            catch(InterruptedException e){
//                System.out.println("Error");
//            }
//        }
//    }
//}

//class Child2 implements Runnable{
//    public void run(){
//        for(int i = 0; i < 3; i++){
//            System.out.println("I'm child 2");
//            try{
//                Thread.sleep(10);
//            }
//            catch(InterruptedException e){
//                System.out.println("Error");
//            }
//        }
//    }
//}

public class Egrunnable {
    public static void main(String[] args){
        Runnable o1 = () -> { //lambda function
                for (int i = 0; i < 3; i++) {
                    System.out.println("I'm child 1");
                    try {
                        Thread.sleep(10);
                    }
                    catch (InterruptedException e) {
                        System.out.println("Error");
                    }
                }
        };
        Runnable o2 = new Runnable() { // anonymous function
            public void run(){
                for(int i = 0; i < 3; i++){
                    System.out.println("I'm child 2");
                    try{
                        Thread.sleep(10);
                    }
                    catch(InterruptedException e){
                        System.out.println("Error");
                    }
                }
            }
        };

        Thread t1 = new Thread(o1);
        Thread t2 = new Thread(o2);

        t1.start();
        t2.start();
    }
}
