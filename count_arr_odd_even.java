package main;

public class count_arr_odd_even {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9,10};
		int c=0,d=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				c++;
				System.out.println("even: "+i);
			}
			else {
				d++;
				System.out.println("odd: "+i);
			}
		}
		System.out.println("Count of even : "+c);
		System.out.println("Count of odd : "+d);
	}
	

}
