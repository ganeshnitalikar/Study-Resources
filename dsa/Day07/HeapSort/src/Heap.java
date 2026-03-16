
public class Heap {
	private int SIZE;
	
	public Heap(int size) {
		SIZE = size;
	}
	
	public void heapify(int arr[]) {
		for(int i = SIZE / 2 ; i >= 1 ; i--) {
			//3. adjust position of new root
			int pi = i;
			int ci = pi * 2;
			while(ci <= SIZE) {
				//3.1 find index of max child
				if((ci + 1) <= SIZE && arr[ci + 1] > arr[ci])
					ci = ci + 1;
				//3.2 if parent is already maximum than max child
				if(arr[pi] > arr[ci])
					break;
				//3.3 if parent is less than max child
				int temp = arr[pi];
				arr[pi] = arr[ci];
				arr[ci] = temp;
				//3.4 update parent and child index
				pi = ci;
				ci = pi * 2;
			}
		}
	}
	
	public void deleteHeap(int arr[]) {
		for(int i = 1 ; i < arr.length ; i++) {
			//1. swap first and last element
			int max = arr[1];
			arr[1] = arr[SIZE];
			arr[SIZE] = max;
			//2. decrement size of heap by one
			SIZE--;
			//3. adjust position of new root
			int pi = 1;
			int ci = pi * 2;
			while(ci <= SIZE) {
				//3.1 find index of max child
				if((ci + 1) <= SIZE && arr[ci + 1] > arr[ci])
					ci = ci + 1;
				//3.2 if parent is already maximum than max child
				if(arr[pi] > arr[ci])
					break;
				//3.3 if parent is less than max child
				int temp = arr[pi];
				arr[pi] = arr[ci];
				arr[ci] = temp;
				//3.4 update parent and child index
				pi = ci;
				ci = pi * 2;
			}
		}
	}
	
	public void heapSort(int arr[]) {
		//1. create heap of given array
		heapify(arr);
		//2. delete all elements from heap 
		deleteHeap(arr);
	}

}




