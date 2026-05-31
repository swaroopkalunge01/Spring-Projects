package Cognition_Programs;
class l extends Thread{
    public void run(){
        System.out.println("Is Alive Method");
    }
}
class isalive {
    public static void main(String[] args){
        l t1 = new l();
        l t2 = new l();
        System.out.println(t1.isAlive());
        t1.start();
        System.out.println(t1.isAlive());
        t2.start();
    }
}