import java.util.Scanner;

public class Quicksort2 {

    // Partition for Descending Order
    static int partition(long arr[], int low, int high) {

        long pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] >= pivot) {
                i++;

                long temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        long temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    static void quickSort(long arr[], int low, int high) {

        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");

        int n = sc.nextInt();

        long arr[] = new long[n];
        long sum = 0;

        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
            sum += arr[i];
        }

        quickSort(arr, 0, n - 1);

        System.out.print("Sorted: ");
        for (long x : arr)
            System.out.print(x + " ");
        System.out.println();

        System.out.print("Top 5: ");
        long topSum = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
            topSum += arr[i];
        }
        System.out.println();

        double topAverage = (double) topSum / 5;
        System.out.printf("Average of Top 5: %.2f\n", topAverage);

        double overallAverage = (double) sum / n;

        int count = 0;
        for (long x : arr) {
            if (x > overallAverage)
                count++;
        }

        System.out.println("Values Above Overall Average: " + count);

        sc.close();
    }
}
