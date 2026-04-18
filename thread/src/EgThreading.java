class Thread1 extends Thread{
    public void run(){
        for(int i = 0; i < 3; i++) {
            System.out.println("I'm Thread 1");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                System.out.println("Error in running thread");
            }
        }
    }
}

class Thread2 extends Thread{
    public void run(){
        for(int i = 0; i < 3; i++) {
            System.out.println("I'm Thread 2");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                System.out.println("Error in running thread");
            }
        }
    }
}

public class EgThreading{
    public static void main(String[] args){
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        t1.start();
        t2.start();
    }
}