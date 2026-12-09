package binaryHeap;

public class MinFixHeap {

	void fixBinaryHeap(int array[], int n, int i) {
		int min = i; //ubah dari max menjadi min
		int l = 2*i+1; //index left
		int r = 2*i+2; //index right
		
		//ubah'>' menjadi '<' untuk mencari child terkecil
		if(l < n && array[i] < array[min]) {
			min = l;
		}
		//ubah'>' menjadi '<' untuk mencari child terkecil
		if(r < n && array[r] < array[min]) {
			min = r;
		}
		if(min != i) {
			int tukar = array[i];
			array[i] = array[min];
			array[min] = tukar;
			
			fixBinaryHeap(array, n ,i);
		}
	}
	
	void buildHeap(int array[]) {
		int n = array.length;
		for(int i = n/2 -1; i >= 0; i--) {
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
		MinFixHeap fx = new MinFixHeap();
		fx.buildHeap(array);
		System.out.println("Min Binary Heap");
		fx.printHeap(array);
	}

}
