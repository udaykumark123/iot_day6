package ptday7;

public class ptday85 {
	

	    static void mergeSort(String[] a, int left, int right) {

	        if (left >= right) {
	            return;
	        }

	        int mid = (left + right) / 2;

	        mergeSort(a, left, mid);
	        mergeSort(a, mid + 1, right);

	        String[] temp = new String[right - left + 1];

	        int i = left;
	        int j = mid + 1;
	        int k = 0;

	        // Merge two sorted parts
	        while (i <= mid && j <= right) {

	            if (a[i].compareTo(a[j]) < 0) {
	                temp[k++] = a[i++];
	            } else {
	                temp[k++] = a[j++];
	            }
	        }

	        // Remaining left elements
	        while (i <= mid) {
	            temp[k++] = a[i++];
	        }

	        // Remaining right elements
	        while (j <= right) {
	            temp[k++] = a[j++];
	        }

	        // Copy back to original array
	        for (i = 0; i < temp.length; i++) {
	            a[left + i] = temp[i];
	        }
	    }

	    public static void main(String[] args) {

	        String[] names = {
	            "Ravi",
	            "Anil",
	            "Kiran",
	            "Bala",
	            "Suresh",
	            "Arun",
	            "Manoj",
	            "Vijay"
	        };

	        mergeSort(names, 0, names.length - 1);

	        System.out.println("Sorted Names:");

	        for (String name : names) {
	            System.out.println(name);
	        }
	    }
	}

	