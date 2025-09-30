package main;

public class largerow_largecol {
	public static void main(String[] args) {
		int[][] arr = {{1,0,5},{1,9,10},{3,9,8}};
		 
//row max
		for(int i=0;i<3;i++) {
			int maxrow=arr[0][0];
			for(int j=0;j<3;j++) {
				if(arr[i][j]>maxrow) {
					maxrow=arr[i][j];
				}
			}
			System.out.println("row max: "+(i+1)+" "+maxrow);
		}
//col max		
		
		for(int j=0;j<3;j++) {
			int maxcol=arr[0][0];
			for(int i=0;i<3;i++) {
				if(arr[i][j]>maxcol) {
					maxcol=arr[i][j];
				}
			}
			System.out.println("col max: "+(j+1)+" "+maxcol);
		}
	}

}
