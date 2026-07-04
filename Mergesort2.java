import java.util.Scanner;

public class Mergesort2 {

    static void merge(int arr[], int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }

    static void mergeSort(int arr[], int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");

        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        mergeSort(arr, 0, n - 1);

        System.out.print("Sorted: ");
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();

        int median;
        if (n % 2 == 1)
            median = arr[n / 2];
        else
            median = (arr[n / 2 - 1] + arr[n / 2]) / 2;

        int count = 0;
        for (int x : arr) {
            if (x > median)
                count++;
        }

        int difference = arr[n - 1] - arr[0];

        System.out.println("Median: " + median);
        System.out.println("Orders Above Median: " + count);
        System.out.println("Difference: " + difference);

        sc.close();
    }
}
