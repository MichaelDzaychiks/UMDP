package binaryHeap;

class BinaryHeap{
	int heapSize;
	int [] heap;
	
	public BinaryHeap(int maxSizeArray) {
		heapSize = 0;
		heap = new int[maxSizeArray];
	}
	public boolean isEmpty() {
		return heapSize == 0;
	}
	public boolean isFull() {
		return heapSize == heap.length;
	}
	
	public int index_parent(int i) { //mengetahui index parent
		return (i-1)/2;
	}
	public int index_child(int i, int k) { //mengetahui index anak
		return 2 * i + k;
	}
	
	public void percolateUp (int childIdx) {
		int temp = heap[childIdx];
		while(childIdx > 0 && temp < heap[index_parent(childIdx)]) {
			//pertukaran
			heap[childIdx] = heap[index_parent(childIdx)];
			childIdx = index_parent(childIdx);
		}
		heap[childIdx] = temp;
	}
	public void insert(int x) {
		if(isFull()) {
			System.out.println("Binary Heap Penuh");	
		}
		heap[heapSize] = x;
		percolateUp(heapSize++);
	}
	public int minimum_child (int index) {
		int minChild = index_child(index,1);
		int k = 2;
		int child_2 = index_child(index,k);
		while((k <= 2) && child_2 < heapSize) {
			if(heap[child_2] < heap[minChild]) {
				minChild = child_2;
			}
			k++;
		}
		return minChild;
	}
	public void percolateDown(int index_parent) {
		int child;
		int temp = heap[index_parent];
		while (index_child(index_parent, 1) < heapSize) {
			child = minimum_child(index_parent);
			if(heap[child] < temp) {
				heap[index_parent] = heap[child];
			} else {
				break;
			}
			index_parent = child;
		}
		heap[index_parent] = temp;
	}
	public int delete() { //karena minHeap maka yang dihapus adalah data min
		int ind = 0;
		if(isEmpty()) {
			System.out.println("Binary Heap Kosong");
		}
		int x = heap[ind];
		heap[ind] = heap[heapSize-1]; //menggantikan posisi index 0
		heapSize--;
		percolateDown(ind);
		return x;
	}
	public void printHeap() {
		if(isEmpty()) {
			System.out.println("Binary Heap Kosong");
			return;
		}
		System.out.println("----MinHeap----");
		for(int i = 0; i < heapSize; i++) {
			System.out.println(heap[i] + " ");
		}
		System.out.println();
	}
	
}

public class MinHeap {
	public static void main(String[] args) {
		BinaryHeap minHeap = new BinaryHeap(10);
		minHeap.insert(40);
		minHeap.insert(20);
		minHeap.insert(5);
		minHeap.insert(55);
		minHeap.insert(76);
		minHeap.insert(31);
		minHeap.insert(3);
		minHeap.printHeap();
		
	}
}
