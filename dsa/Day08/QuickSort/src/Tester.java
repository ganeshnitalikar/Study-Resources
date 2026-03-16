import java.util.Arrays;

public class Tester {
	
	public static void quickSort(int arr[], int left, int right) {
		//0. stop if invalid partition or single element partition
		if(left >= right)
			return;
		//1. select pivot element from array elements - arr[left]
		//int pivot = arr[left];
		//2/3 arrange lesser elements on left side and greater elements on right side of pivot
		int i = left, j = right;
		while(i < j) {
			//a. find element greater than pivot
			for( ; i <= right && arr[i] <= arr[left] ; i++);
			//b. find element less or equal to pivot
			for( ; arr[j] > arr[left] ; j--);
			//c. swap ith element with jth element if they are not crossed
			if(i < j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		//d. swap jth element with pivot if both crossed each other
		int temp = arr[j];
		arr[j] = arr[left];
		arr[left] = temp;
		//4. sort left and right partition of pivot individually
		quickSort(arr, left, j-1);
		quickSort(arr, j+1, right);
		
	}

	public static void main(String[] args) {
		int arr[] = {66, 33, 99, 11, 77, 22, 55};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		quickSort(arr, 0, arr.length-1);
		
		System.out.println("Array after sort : " + Arrays.toString(arr));
	}

}
