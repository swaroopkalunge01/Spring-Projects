package Cognition_Programs;

class FinalizedMethod {

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalize method called before garbage collection!");
    }
}

public class finalizemethod {
    public static void main(String[] args) {
        FinalizedMethod obj = new FinalizedMethod();

        System.out.println("Hashcode is " + obj.hashCode());

        obj = null;  // Make object eligible for garbage collection

        System.gc(); // Request garbage collection

        System.out.println("End of main method");
    }
}
