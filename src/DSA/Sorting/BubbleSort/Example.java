package DSA.Sorting.BubbleSort;

public class Example {

    public static void main(String[] args) {
        int [] arr = {5, 1, 4, 2, 8};
        System.out.println("Before sorting:");
        for(int num : arr){
            System.out.print(num + " ");
        }
        bubbleSort(arr);
        System.out.println("\nAfter sorting:");
        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    public static void bubbleSort(int [] arr){
        int x =  arr.length;

        for(int i = 0; i < x - 1; i++){

            for(int j =  0; j < x - i - 1; j++){

                if(arr[j] > arr[j + 1]){

                    // swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

    }

}
