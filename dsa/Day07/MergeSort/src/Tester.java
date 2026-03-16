import java.util.Arrays;

public class Tester {
	
	public static void mergeSort(int arr[], int left, int right) {
		//0. if array is of single element the stop
		if(left == right)
			return;
		//1. divide array into two parts
		int mid = (left + right) / 2;
		//2. sort both partitions individually
		mergeSort(arr, left, mid);
		mergeSort(arr, mid + 1, right);
		//3. merge both partition into temp array in sorted order
		int size = right - left + 1;
		int temp[] = new int[size];
		int i = left, j = mid + 1, k = 0;
		while(i <= mid && j <= right) {
			// compare ith element with jth element
			if(arr[i] < arr[j]) {
				temp[k] = arr[i];
				i++;
				k++;
			}else {
				temp[k] = arr[j];
				j++;
				k++;
			}
		}
		//if left partition is finished, then add elements of right partition into temp array
		while(j <= right) {
			temp[k] = arr[j];
			j++;
			k++;
		}
		//if right partition is finished, then add elements of left partition into temp array
		while(i <= mid) {
			temp[k] = arr[i];
			i++;
			k++;
		}
		//4. over write temp array into original
		for(i = 0 ; i < size ; i++)
			arr[left + i] = temp[i];
	}

	public static void main(String[] args) {
		int arr[] = {7, 1, 9, 6, 8, 3, 2};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		mergeSort(arr, 0, arr.length-1);
				
		System.out.println("Array after sort : " + Arrays.toString(arr));


	}

}
