package main;

public class duplicate_element {
	public static void main(String[] args) {
		int[] arr= {1,2,3,45,2,5,5};
		for(int i=0;i<arr.length;i++) 
		{
			for(int j=i+1;j<arr.length;j++) 
			{
				if(arr[i]==arr[j]&& i!=j) 
				{
					System.out.println(arr[i]);
					break;
				}
				
	}
}	
	}

}
