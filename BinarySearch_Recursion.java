public class BinarySearch_Recursion {
    public static void doBinarySearch(int []arr, int ele, int low, int high){
        if(low>high){
            System.out.println("-1");
        }
        int mid = (low + high)/2;
        if(arr[mid] == ele){
            System.out.println(mid);
        }else if(ele>mid){
            doBinarySearch(arr, ele, mid + 1, high);
        }else {
            doBinarySearch(arr, ele, low, mid - 1);
        }
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4};
        int ele = 3;
        int low = 0;
        int high = arr.length -1;
        doBinarySearch(arr, ele,low, high);
    }
}

        
