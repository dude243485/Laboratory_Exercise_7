public class Bubble_sort {
    public static void main(String[] args) {
        int[] myArr = {3, 5, 6, 4, 1, 9, 2};
        sort(myArr);
        for (int i : myArr){
            System.out.print(i + ", ");
        }
        System.out.println();
    }
    public static void sort (int[] arr)
    {
        for (int i =0; i < arr.length; i++)
        {
            for (int j = 0; j < arr.length - i -1; j++)
            {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

}
