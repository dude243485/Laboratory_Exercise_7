import java.util.*;

public class BucketSort {
    public static void bucketSorter(int[] arr) {
        if (arr.length <= 0) return;

        //Find the maximum and minimum values
        int min = arr[0], max = arr[0];
        for (int num : arr){
            if (num < min) min = num;
            if (num > max) max = num;
        }

        //create buckets (number of buckets can be adjusted)
        int bucketCount = (max - min) / arr.length + 1;
        List<Integer>[] buckets = new ArrayList[bucketCount];
        for (int i = 0; i < bucketCount; i++ ){
            buckets[i] = new ArrayList<>();
        }

        //Distribute elements into buckets
        for (int num : arr){
            int index = (num - min) / arr.length;
            buckets[index].add(num);
        }

        //sort each bucket and put them back into the array
        int index = 0;
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket);
            for (int num : bucket) {
                arr[index++] = num;
            }

        }
    }

    public static void main(String[] args) {
        int[] data = {42, 32, 33, 52, 37, 47, 51};
        bucketSorter(data);
        System.out.print(Arrays.toString(data));
    }
}
