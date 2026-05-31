package Java_Kunal.simpleprograms;

public class multidiamentional_addition_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		//creating two matrix
		int a[][]= {{1,3,4},{3,4,5}};
		int b[][]= {{1,3,4},{3,4,5}};
		
		
		//cretaing another matrix to store the sum of two matrix
		
		int c[][]=new int[2][3];
		
		// adding and printing addition of 2 metrices
		
		for(int i=0;i<2;i++)// 1<2
		{
			for(int j=0;j<3;j++)
			{
	 c[i][j]=a[i][j]+b[i][j];
	 System.out.print(c[i][j] +" "); //new line
			}
			System.out.println();
		}
	}

}
