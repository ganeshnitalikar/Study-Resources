package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		//int[][] arr = new int[3][3]; // default value 0 -- heap section
		//int[] arr[] = new int[3][3]; // default value 0 -- heap section
		//int arr[][] = new int[3][3]; // default value 0 -- heap section
		
		//double[][] arr = new double[][] { {1.1,2.1,3.1} , {4.1,5.1,6.1}}; // 2 Rows * 3 cols
		double[][] arr = { {1.1,2.1,3.1} , {4.1,5.1,6.1}}; // 2 Rows * 3 cols
		
		/* 
		for(int row = 0 ; row < 2 ; row++) {
			for(int col = 0 ; col < 3 ; col++) {
				System.out.print(arr[row][col] + " ");
			}
			System.out.println();
		}*/
		int[][] rarr = new int[4][]; 
		rarr[0] = new int[1]; 
		rarr[1] = new int[2];
		rarr[2] = new int[3];
		rarr[3] = new int[4];
		
		for(int i = 0 ; i < rarr.length ; i++ ) {
			for(int j = 0 ; j < rarr[i].length ; j++) {
				System.out.print(rarr[i][j] + " ");
			}
			System.out.println();
		}
		
	}

}






