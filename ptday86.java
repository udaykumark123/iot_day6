package ptday7;

public class ptday86 {


	    static void quickSort(int[] arr, int low, int high) {

	        if (low < high) {

	            int pivotIndex = partition(arr, low, high);

	            // Sort left side
	            quickSort(arr, low, pivotIndex - 1);

	            // Sort right side
	            quickSort(arr, pivotIndex + 1, high);
	        }
	    }

	    static int partition(int[] arr, int low, int high) {

	        int pivot = arr[high];

	        int i = low - 1;

	        for (int j = low; j < high; j++) {

	            if (arr[j] < pivot) {

	                i++;

	                int temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;
	            }
	        }

	        // Put pivot in correct position
	        int temp = arr[i + 1];
	        arr[i + 1] = arr[high];
	        arr[high] = temp;

	        return i + 1;
	    }

	    public static void main(String[] args) {

	        int[] arr = {50, 20, 70, 10, 90, 30, 40};

	        quickSort(arr, 0, arr.length - 1);

	        System.out.println("Sorted Array:");

	        for (int x : arr) {
	            System.out.print(x + " ");
	        }
	    }
	}

	

