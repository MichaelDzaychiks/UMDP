package binaryHeap;

public class FixHeap {
	void fixBinaryHeap(int array[], int n, int i) {
		int max = i;
		int l = 2*i + 1; //index left
		int r = 2*i + 2; //index right
		
		if(l < n && array[l] > array[max]) {
			max = 1;
		} else if(r < n && array[r] > array[max]) {
			max = r;
		} else if(max != i) {
			int tukar = array[i];
			array[i] = array[max];
			array[max] = tukar;
			
			fixBinaryHeap(array, n, max);
		}
	}
	
	void buildHeap(int array[]) {
		int n= array.length;
		for(int i = n; i >= 0; i--) {
			fixBinaryHeap(array, n, i);
		}
	}
	void printHeap(int array[]) {
		int n = array.length;
		for(int i = 0; i < n; i++) {
			System.out.println(array[i] + " ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		int array[] = {16,4,10,14,7,9,3,2,8,1};
		FixHeap fx = new FixHeap();
		fx.buildHeap(array);
		System.out.println("Binary Heap");
		fx.printHeap(array);
	}
}
