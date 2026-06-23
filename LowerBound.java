public class LowerBound {
    public static void findLowerBound(int []arr, int x ){
        int low = 0;
        int high = arr.length - 1;
        int mid = (low + high)/2;
        
            if(arr[low]>x || arr[low] == x){
                System.out.println(i);
                break;
            }else{
                low = mid + 1;
            }
        }
    }
    public static void main(String[] args) {
        int []arr = {3,4,4,5,8};
        int x = 5;
        findLowerBound(arr, x);
    }
}
