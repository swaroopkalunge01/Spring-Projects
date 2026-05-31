package Cognition_Programs;
/*public class Arrayclone{
    public static void main(String[] args){
        int array[] = {1,2,3,4,5};

        for(int i : array)
        System.out.print(i+" ");

        System.out.println("\nPrinting Clone Of The Array");

        int carr[] = array.clone();
        for(int i : carr)
        System.out.print(i+" ");
        System.out.println("\nAre Both Equal");
        System.out.println(array==carr);
        System.out.println(Arrays.equals(array,carr));

    }
}*/
public class Arrayclone{
    public static void main(String[] args){
        int original[] = {1,2,3,4,5};
        int copy[] = new int[original.length];

        for(int i=0;i<original.length;i++){
            copy[i] = original[i]; 
            System.out.print(copy[i]+ " ");
        }
    }
}