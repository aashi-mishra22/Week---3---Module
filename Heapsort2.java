import java.util.*;

public class Heapsort2 {

    static void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;

        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void heapSort(int arr[]) {
        int n = arr.length;

        // Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        // Sort
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");

        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter " + n + " elements:");

        double sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        heapSort(arr);

        // Print sorted array
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
        System.out.println();

        int fastest = arr[0];
        int slowest = arr[n - 1];

        double average = sum / n;

        int count = 0;

        for (int x : arr) {
            if (x < average)
                count++;
        }

        double percentage = (count * 100.0) / n;

        System.out.println("Fastest: " + fastest);
        System.out.println("Slowest: " + slowest);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Cases faster than average: " + count);
        System.out.printf("Percentage faster than average: %.2f%%\n", percentage);
    }
}
