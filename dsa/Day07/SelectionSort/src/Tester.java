import java.util.Arrays;

public class Tester {
	
	public static void selectionSort(int arr[], int N) {
		//4. repeat steps until array is sorted (N-1)
		for(int i = 0 ; i < N-1 ; i++) {
			//1. select one position of array - i
			//2. find index of smallest element amongst remaining elements
			int minIndex = i;
			for(int j = i + 1 ; j < N ; j++) {
				if(arr[j] < arr[minIndex])
					minIndex = j;
			}
			//3. swap selected position element and minimum element
			int temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
			
		}
	}

	public static void main(String[] args) {
		int arr[] = {44, 11, 55, 22, 66, 33};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		selectionSort(arr, arr.length);
				
		System.out.println("Array after sort : " + Arrays.toString(arr));

	}

}
