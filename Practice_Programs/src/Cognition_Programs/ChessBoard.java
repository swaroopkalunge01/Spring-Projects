package Cognition_Programs;
public class ChessBoard{
    public static void main(String[] args){
        int size = 8;
        char[][] board = new char[size][size];
        
        for(int row = 0; row < size; row ++){
            for(int col = 0; col < size; col ++ ){
                if((row + col) % 2 == 0){
                    System.out.print("W  ");
                }
                else{
                        System.out.print("B  ");
                    }
            }
            System.out.println();
        }
    }
}