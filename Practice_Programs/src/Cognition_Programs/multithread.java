package Cognition_Programs;
class A extends Thread {
    public void run(){
        try {
            for(int i = 1;i<=5;i++){
                System.out.println("Swaroop");
                Thread.sleep(1000); 
            }
        } catch (InterruptedException i) {
        }
    }
}
public class multithread {
    public static void main(String[] args)throws InterruptedException{
        A t = new A();
        t.start();
        for(int i = 1;i<=5;i++){
            System.out.println("Bull");
        }
    }
}