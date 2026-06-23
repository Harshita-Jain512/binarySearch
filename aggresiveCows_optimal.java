import java.util.Arrays;

public class aggresiveCows_optimal {
    public static boolean cows(int []arr,int dist, int k){
        int n=arr.length;
        int cntcows = 1;
          int last = arr[0];
          for(int i=1; i<n; i++){
             if(arr[i]-last >= dist ){
                cntcows++;
                last = arr[i];
             }
             if(cntcows >= k){
                return true;
             }
          }
          return false;
    }
    public static int aggresive(int []arr,int k){
        Arrays.sort(arr);
        int n=arr.length;
        int low = 1;
        int high = arr[n-1];
        while(low<=high){
            int mid =  (low + high)/2;
            if(cows(arr,mid,k) ==  true){
                low = mid+1;
            }else{
                high = mid - 1;
            }
        }
        return high;
    }
    public static void main(String args[]){
        int []arr={0,3,4,7,10,9};
        int k = 4;
        int ans = aggresive(arr, k);
        System.out.println(ans);
    }
}
