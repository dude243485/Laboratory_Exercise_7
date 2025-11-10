import java.util.Arrays;

public class Exercise7 {
    public static void main(String[] args) {
        int[] arrSizes = { 100, 10000, 50000, 100000, 500000, 800000, 1000000};
        long startMilli = System.currentTimeMillis();
        int[] arr = new int[arrSizes[1]];

        for (int i = 0; i < arr.length; i++){
//            int rand = (int)(Math.random() * arr.length) + 1;
//            arr[i] = rand;
            arr[i] = i;
        }
//        HeapSort.heapSort(arr);
        QuickSort.quickSort(arr, 0, arr.length -1);
//        MergeSort.mergeSorter(arr);
//        Bubble_sort.sort(arr);
//        SelectionSort.SelectionSorter(arr);
//        BucketSort.bucketSorter(arr);
//        InsertionSort.insertionSorter(arr);
        System.out.println(Arrays.toString(arr));

        long endMilli = System.currentTimeMillis();
        long runTime = endMilli - startMilli;
        System.out.println("Runtime (milliseconds): " + (endMilli- startMilli) + "ms");

    }
}
