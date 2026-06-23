public class minimumNumberOfDaysToMakeMBounquet {
    public static int lowest(int []arr){
        int lo = arr[arr.length - 1];
        for(int i = 0;i<arr.length ;i++){
            if(arr[i] < lo){
                lo =  arr[i];
            }
        }
        return lo;
    }
    public static int highest(int []arr){
        int hi = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>hi){
                hi = arr[i];
            }
        }
        return hi;
    }
    public static boolean possible(int []arr, int mid, int m, int k){
        int cnt = 0;
        int noOfBo = 0;
        for(int i = 0;i<arr.length; i++){
            if(arr[i]<=mid){
                cnt++;
            }else{
                noOfBo += cnt/k;
                cnt = 0;
            }
        }
        noOfBo += cnt/k;
        if(noOfBo >= m){
            return true;
        }
        return false;
    }
    public static int find(int []arr, int m, int k){
        int low = lowest(arr);
        int high = highest(arr);
        if(m * k > arr.length){
            return -1;
        }
        
        while(low<=high){
            int mid = (low + high)/2;
        if(possible(arr, mid, m, k) == true){
            high = mid - 1;
        }
        else{
            low = mid + 1;
        }
    }
    return low;
}
    public static void main(String[] args) {
        int [] arr = {1,10,3,10,2};
        int m = 3;
        int k = 1;
         System.out.println(find(arr, m, k));
    }
}
