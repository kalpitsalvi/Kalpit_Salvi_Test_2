public class MyJumpSearch{
    public static int jumpSearch(int arr[], int key) {
        int n = arr.length;
        int jump = (int) Math.sqrt(n);
        int prev = 0;

        while (prev < n && arr[Math.min(jump, n) - 1] < key) {
            System.out.println("Jumping block: checking index " + (Math.min(jump, n) - 1) + " (Value: " + arr[Math.min(jump, n) - 1] + ")");
            prev = jump;
            jump += (int) Math.sqrt(n);

            if (prev >= n)
                return -1;
        }
        
        System.out.println("Target is within the block starting at index " + prev);

        while (prev < Math.min(jump, n)) {
            System.out.println("Linear search: checking index " + prev + " (Value: " + arr[prev] + ")");
            if (arr[prev] == key)
                return prev;
            prev++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46};
        int key = 34;

        int result = jumpSearch(arr, key);
        
        System.out.println("-------------------------");
        if (result != -1) {
            System.out.println("Target " + key + " was found at index " + result);
        } else {
            System.out.println("Target " + key + " was not found.");
        }
    }
}
