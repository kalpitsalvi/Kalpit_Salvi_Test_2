public class MyRadixSort {
    public static void main(String[] args) {
        int[] array = {120, 45, 9, 632, 78, 211};
        radixSort(array);
        System.out.print("Final sorted array: ");
        printArray(array);
    }

    static void printArray(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("}");
    }

    static void radixSort(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        
        String[] passNames = {"ones", "tens", "hundreds"};
        int passCount = 0;

        for (int place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(arr, place);
            System.out.print("Array after " + passNames[passCount] + " digit-pass: ");
            printArray(arr);
            passCount++;
        }
    }

    static void countingSortByDigit(int[] arr, int place) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / place) % 10;
            count[digit]++;
        }
        
        for (int i = 1; i < 10; i++) {
            count[i] += count[i-1];
        }
        
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / place) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
}
