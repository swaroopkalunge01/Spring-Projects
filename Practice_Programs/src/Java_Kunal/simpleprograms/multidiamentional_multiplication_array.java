package Java_Kunal.simpleprograms;

public class multidiamentional_multiplication_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int a[][]= {{1,1,1},{2,2,2},{3,3,3}};
     int b[][]= {{1,1,1},{2,2,2},{3,3,3}};
     
     //creating another matrix to store the multiplication
     int c[][]=new int[3][3];   //3 rows & 3 coloumn
     
     //multiply and printing multiplication of 2 matrix
     for(int i=0;i<3;i++) {
    for(int j=0;j<3;j++) {
    	c[i][j]=0;
    	for(int k=0;k<3;k++)
    	{
    		c[i][j]+=a[i][k]*b[k][j];
    	}
    	System.out.print(c[i][j]+" ");
    }
    System.out.println();
     }
     
     
	}

}
