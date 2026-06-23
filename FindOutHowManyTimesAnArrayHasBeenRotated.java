public class FindOutHowManyTimesAnArrayHasBeenRotated {
    public static void FindOut(int [] arr){
        int ans =  Integer.MAX_VALUE;
        int index = -1;
        int low = 0;
        int high = arr.length - 1;
        while(low<=high){
            int mid = (low + high)/2;
            if(arr[low]<=arr[high]){
                if(arr[low]<ans){
                    index = low;
                    ans = arr[low];
                }
            }
            if(arr[low]<=arr[mid]){
                //ans = Math.min(ans, arr[low]);
                if(arr[low]<ans){
                    index = low;
                    ans = arr[low];
                }
                low = mid + 1;
            }else{
                //ans = Math.min(ans, arr[mid]);
                if(arr[mid]<ans){
                    index = mid;
                    ans = arr[mid];
                }
                high = mid  - 1;
            }
        }
        System.out.println(index);
    }
    public static void main(String[] args) {
        int [] arr = {4,5,1,2,3};
        FindOut(arr);
    }
}
