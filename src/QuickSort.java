public class QuickSort {
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            //partition the array and get the pivot index
            int pivotIndex = partition(arr, low, high);

            //Recursively sort the left and right parts
            quickSort(arr, low, pivotIndex -1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; //choose the last element as pivot
        int i = low - 1; //Pointer for smaller element

        for (int j = low; j < high; j++){
            if(arr[j] < pivot) { //if current element is smaller than pivot
                i++;
                //swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
             }
        }
        //place the pivot in the correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
    //Helper to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 5, 6};
        System.out.println("Before sorting:");
        printArray(arr);

        quickSort(arr, 0, arr.length -1);
        System.out.println("After sorting");
        printArray(arr);
    }
}
