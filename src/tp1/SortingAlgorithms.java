package tp1;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class SortingAlgorithms {
	
    private static Runtime runtime = Runtime.getRuntime();
	
	public static Map<Integer, long[]> startSorting(String algorithm, String type, int[] sizes) { // All Cases (except Random)
		Map<Integer, long[]> results = new LinkedHashMap<>(); // Maintains insertion order
        //long[] times = new long[sizes.length];
		
        for(int i = 0; i < sizes.length; i++) {
        	int[] data = generateData(sizes[i], type);
        	
        	// Request garbage collection for a cleaner measurement
            runtime.gc();
            long usedMemoryBefore = runtime.totalMemory() - runtime.freeMemory();
            System.out.println(usedMemoryBefore);
        	
            long startTime = System.nanoTime();
            
            // Select sorting algorithm
            switch (algorithm) {
                case "Selection Sort" -> SortingAlgorithms.selectionSort(data); // O(n²)
                case "Merge Sort" -> SortingAlgorithms.mergeSort(data, new int[data.length], 0, data.length - 1); // O(n log n)
                case "Quicksort" -> SortingAlgorithms.quickSort(data, 0, data.length - 1); // O(n log n) but worst case O(n²) if array already sorted
                case "Heap Sort" -> SortingAlgorithms.heapSort(data); // O(n log n)
                default -> throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
            }
	        	
	        long endTime = System.nanoTime();
	        
	        long usedMemoryAfter = runtime.totalMemory() - runtime.freeMemory();
            System.out.println(usedMemoryAfter);
            System.out.println();
	        long memoryUsedForSort = usedMemoryAfter - usedMemoryBefore;
	        
	        long timeTaken = (endTime - startTime); // elapsedTime Convert to nanoseconds
            // Store size -> [time, memory]
            results.put(sizes[i], new long[]{timeTaken, memoryUsedForSort});
            if(!isSorted(data))
                System.err.println("Something went wrong with " + algorithm + " on " + type + " array of size " + sizes[i]);

	        
            System.out.printf("For %s %s (size %d): Time = %d ns and memory Used = %d bytes%n", algorithm, type, sizes[i], timeTaken, memoryUsedForSort);
	        //System.out.print("For array sorted with " + algorithm + " " + type + " size " + sizes[i] + ":");
	        //System.out.print("  Time taken: " + timeTaken + " ns, ");
	        //System.out.println("  Memory difference: " + memoryUsedForSort + " bytes");
        }
        System.out.println();

        return results;
    }
	
	public static Map<Integer, long[]> startSorting(String algorithm, int[][] randomArrays, int sizesLength) { // Random Case
        Map<Integer, long[]> results = new LinkedHashMap<>(); // Maintains insertion order
        for (int j = 0; j < sizesLength; j++) {
            int[] dataCopy = Arrays.copyOf(randomArrays[j], randomArrays[j].length);
            // Request garbage collection for a cleaner measurement
            runtime.gc();
            long usedMemoryBefore = runtime.totalMemory() - runtime.freeMemory();
            System.out.println(usedMemoryBefore);

            long startTime = System.nanoTime();

            // Select sorting algorithm
            switch (algorithm) {
                case "Selection Sort" -> SortingAlgorithms.selectionSort(dataCopy); // O(n²)
                case "Merge Sort" -> SortingAlgorithms.mergeSort(dataCopy, new int[dataCopy.length], 0, dataCopy.length - 1); // O(n log n)
                case "Quicksort" -> SortingAlgorithms.quickSort(dataCopy, 0, dataCopy.length - 1); // O(n log n) but worst case O(n²) if array already sorted
                case "Heap Sort" -> SortingAlgorithms.heapSort(dataCopy); // O(n log n)
                default -> throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
            }
            
            long endTime = System.nanoTime();
            long timeTaken = endTime - startTime;
            
            long usedMemoryAfter = runtime.totalMemory() - runtime.freeMemory();
            System.out.println(usedMemoryAfter);
            System.out.println();
	        long memoryUsedForSort = usedMemoryAfter - usedMemoryBefore;

            // Store size -> [time, memory]
            results.put(randomArrays[j].length, new long[]{timeTaken, memoryUsedForSort});
            if(!isSorted(dataCopy))
                System.err.println("Something went wrong with " + algorithm + " on random array of size " + randomArrays[j].length);
            System.out.printf("For %s Random (size %d): Time = %d ns and memory Used = %d bytes%n", algorithm, randomArrays[j].length, timeTaken, memoryUsedForSort);
        }
        return results;
	}
	
	
	public static int[] generateData(int size, String type) {
        int[] data = new int[size];
        
        if(type.equals("Reversed"))
        	for (int i = 0; i < size; i++)
                data[i] = size - i;
            
        else //Sorted
        	for (int i = 0; i < size; i++) 
        		data[i] = i + 1; // from 1 to size
            

        if (type.equals("Random")) {
        	Random rand = new Random();
            for (int i = data.length - 1; i > 0; i--) {
                int j = rand.nextInt(i + 1);
                
                // Swap
                int temp = data[i];
                data[i] = data[j];
                data[j] = temp;
            }
        }        
        return data;
    }

    public static boolean isSorted(int[] arr) {
	    // If the array is null or has 0 or 1 element, it's trivially sorted.
	    if (arr == null || arr.length < 2) {
	        return true;
	    }
	    // Iterate over the array and check if each element is greater than or equal to the previous one.
	    for (int i = 1; i < arr.length; i++) {
	        if (arr[i] < arr[i - 1]) {
	            return false;
	        }
	    }
	    return true;
	}
    
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            //Search for the min Index
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            
            //Swap
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    /*
    private static void mergeSort1(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort1(arr, left, mid);
            mergeSort1(arr, mid + 1, right);
            merge1(arr, left, mid, right);
        }
    }

    private static void merge1(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];
        }
        while (i <= mid) 
        	temp[k++] = arr[i++];
        while (j <= right) 
        	temp[k++] = arr[j++];

        // the all value of table temp put it in arr at the left index
        System.arraycopy(temp, 0, arr, left, temp.length); 
    }
    
*/
    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) 
            return;
        
        int mid = left + (right - left) / 2;
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        
        // If the largest element in the left half is less than or equal 
        // to the smallest element in the right half, then the subarray is already sorted.
        // [_, _, _, ...., 5] [6, _, _, ....]
        if (arr[mid] <= arr[mid + 1]) 
            return;
        
        merge(arr, temp, left, mid, right);
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        // Copy the relevant slice of arr into temp.
        System.arraycopy(arr, left, temp, left, right - left + 1);
        
        int i = left, j = mid + 1;
        for (int k = left; k <= right; k++) {
            // Left subarray is exhausted.
            if (i > mid) { 
                arr[k] = temp[j++];
            } else
                // Right subarray is exhausted.
                if (j > right) { 
                arr[k] = temp[i++];
            } else 
                // Left element is smaller.
                if (temp[i] <= temp[j]) { 
                arr[k] = temp[i++];
            } 
            // Right element is smaller.
            else { 
                arr[k] = temp[j++];
            }
        }
    }

    /*

    // Use insertion sort for small subarrays.
    if (right - left <= INSERTION_SORT_THRESHOLD) {
        insertionSort(arr, left, right);
        return;
    }
    private static void insertionSort(int[] arr, int left, int right) {
    for (int i = left + 1; i <= right; i++) {
        int key = arr[i];
        int j = i - 1;
        while (j >= left && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;
    }
}
     */
    
    
    /*
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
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
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
*/
    
    public static void quickSort(int[] arr, int low, int high) {
        while (low < high) {
            int pivotIndex = low + (int) (Math.random() * (high - low + 1));
            // pivot go to the end
            int temp = arr[pivotIndex];
            arr[pivotIndex] = arr[high];
            arr[high] = temp;

            // Partition the array and get the pivot index.
            int pi = partition(arr, low, high);

            // Recurse on the smaller partition to reduce recursion depth.
            if (pi - low < high - pi) {
                quickSort(arr, low, pi - 1);
                low = pi + 1;  // Tail recursion elimination: update low for the larger partition.
            } else {
                quickSort(arr, pi + 1, high);
                high = pi - 1;
            }
        }
    }

    private static int partition(int[] arr, int low, int high) {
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
        // put pivot in the middle 
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1; //(right are bigger than pivot)
    }

    public static void heapSort(int[] arr) {
        int length = arr.length;
        // Build max heap
        for (int i = length / 2 - 1; i >= 0; i--) {
            heapify(arr, length, i);
        }

        for (int i = length - 1; i > 0; i--) {
        	int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            if(arr.length == 10) {
            	for (int y = 0; y< i;y++)
            		System.out.print(" " + arr[y]);
            System.out.println();
            }

            // rebuild the heap after the swap
            heapify(arr, i, 0);
        }
    }

    // Iterative heapify method to avoid recursion overhead
    private static void heapify(int[] arr, int length, int largest) {
        while (true) {
            int left = 2 * largest + 1;
            int right = 2 * largest + 2;
            int candidate = largest;
            
            if (left < length && arr[left] > arr[candidate]) {
                candidate = left;
            }
            if (right < length && arr[right] > arr[candidate]) {
                candidate = right;
            }
            if (candidate != largest) {
                int temp = arr[largest];
                arr[largest] = arr[candidate];
                arr[candidate] = temp;
                largest = candidate;
            } else {
                return;
            }
        }
    }
}
