public class painters_partition {
    public static int countPainter(int []arr, int mid){
        int painter = 1;
        int noOfBoards = 0;
        for(int i = 0;i<arr.length;i++){
            if(noOfBoards + arr[i]<=mid){
                noOfBoards+=arr[i];
            }else{
                painter++;
                noOfBoards = arr[i];
            }
        }
        return painter;
    }
    public static int maximum(int []arr){
        int largest = arr[0];
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static int sum(int []arr){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static int findPaintersPartition(int[]arr, int k){
        if(k>arr.length){
            return -1;
        }
        int low = maximum(arr);
        int high = sum(arr);
        while(low<=high){
            int mid = (low + high)/2;
            if(countPainter(arr, mid) <= k){
                high = mid - 1;
            }else {
                low = mid + 1;
            }
        }
        return low;
    }
    public static void main(String[] args) {
        int []arr = {5,5,5,5};
        int k=2;
        System.out.println(findPaintersPartition(arr,k));
    }
}
