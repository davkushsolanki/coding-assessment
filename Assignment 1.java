public class Main {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6};

        int n = arr.length;
        int total = 0;
        int sum = 0;

        
        total = (n + 1) * (n + 2) / 2;

        
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }

        int missing = total - sum;

        System.out.println("Missing number is: " + missing);
    }
}