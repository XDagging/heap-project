
public class Heap {

//the actual storage structure for your heap
    private int[] arr;
    private int index;

//constructor for your heap
//feel free to make one that takes in an array if you prefer for your testing purposes.
//note that we will not be inserting more than 100 elements into our array so you need not worry about re-sizing
//the array
    public Heap() {
        arr = new int[100];
    }

//create this function to add elements to your heap
//all heap properties must be preserved
// 5 points



    public void add(int toAdd) {   
       
        arr[index] = toAdd;
       
        siftUp(index);
        index++;
        



    }

//remove the largest element of the heap (the root) and re-heapafy
//5 points
    public void removeMax() {
        if (index == 0) return;
        
        arr[0] = arr[index - 1];
        arr[index - 1] = 0;
        index--;
        siftDown(0);
    }

    public int peek() {
        if (index == 0) {
            System.out.println("this isn't possible bc it's empty");
            return -1;
        }
        return arr[0];
    }

//this should check and alter the tree after an item is inserted
//3 points
    private void siftUp(int index) {
        if (index <= 0) {
            return;
        }

        int parentIndex = (index - 1) / 2;

        if (arr[parentIndex] < arr[index]) {
            int temp = arr[index];
            arr[index] = arr[parentIndex];
            arr[parentIndex] = temp;
            siftUp(parentIndex);
        }
    }

//this should check and alter the tree after an item is deleted.
//3 points
    private void siftDown(int index) {
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        int largest = index;

        if (leftChildIndex < this.index && arr[leftChildIndex] > arr[largest]) {
            largest = leftChildIndex;
        }

        if (rightChildIndex < this.index && arr[rightChildIndex] > arr[largest]) {
            largest = rightChildIndex;
        }

        if (largest != index) {
            int temp = arr[index];
            arr[index] = arr[largest];
            arr[largest] = temp;
            siftDown(largest);
        }
    }

//4 points for syntax conventions.
}
