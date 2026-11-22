public class QuickSort {
    
    public void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int arr[], int low, int high) {
        int p = arr[high]; 
        int i = low - 1;       
        
        for (int j = low; j < high; j++) {
            if (arr[j] < p) {
                i++;
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }
        
        int t = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = t;
        
        return i + 1; 
    }
}