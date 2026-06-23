import java.util.Arrays;

public class AggresiveCows_brute {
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
        int limit = arr[n-1] - arr[0];
        for(int i = 1; i<=limit; i++){
            if(cows(arr,i,k) ==  false){
                return (i-1);
            }
        }
        return limit;
    }
    public static void main(String args[]){
        int []arr={0,3,4,7,10,9};
        int k = 2;
        int ans = aggresive(arr, k);
        System.out.println(ans);
    }
}
