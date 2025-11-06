package bubblesort;

import java.util.Arrays;

public class Descendingorder {

	public static void BubbleSort(int []arr) {
		
	
	int n=arr.length;
	for(int i=0; i<n-1; i++) {
		for(int j=0; j<n-i-1; j++) {
			//Change >to <to sort in desc order
			if (arr[j] <arr[j+1] ){
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
		}
	}
	
	}
	public static void main(String[] args) {
		int[] data = { 64, 34, 25, 12, 22, 11, 90 };
		BubbleSort(data);
		System.out.println(Arrays.toString(data));
		
	}
}
