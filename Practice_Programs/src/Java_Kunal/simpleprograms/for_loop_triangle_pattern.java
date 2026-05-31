package Java_Kunal.simpleprograms;

public class for_loop_triangle_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				 int i,j,k;
			     for(i=5;i>=1;i--) //row
			     {
			    	 for(k=0;k<5-i;k++)  //space 0<5-0=4
			    	 {
			    		 System.out.print(" ");
			    		 
			    	 }
			    	 for(j=1;j<=i;j++)  //1<=1
			    	 {
			    		 System.out.print("*");
			    	 }
			    	 System.out.println();
			}

		}
	
	}

