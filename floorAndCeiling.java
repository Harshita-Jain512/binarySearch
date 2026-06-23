public class floorAndCeiling {
    private static void findFloorAndCeiling(int[] arr, int target) {
        int low=0;
        int high=arr.length-1;
        int floor = -1;
        int ceiling = -1;

        while (low<=high){
            int mid=(high+low)/2;

            if(arr[mid]==target){
                floor=arr[mid];
                ceiling=arr[mid];
                break;
                //System.out.println("floor::"+arr[mid]+"ceiling"+arr[mid]);
            }
            else if(arr[mid]<target){
floor=arr[mid];
                low=mid+1;
            }
            else{
                ceiling=arr[mid];
                high=mid-1;
            }
        }
        System.out.println("floor:: "+floor+" ceiling:: "+ceiling);
    }
            /*if(isNotExist(x, arr)){
              if(arr[mid]>x){
                  ans = arr[mid];
                  high = mid - 1;
              }else{
                low = mid + 1;
              }
              System.out.println( "the ceiling of x is :" +ans);
            }
        }
    }
    public static boolean isNotExist(int x, int []arr){
        for(int i = 0;i<arr.length; i++){
            if(x != arr[i]){
                return true;
            }
        }
        return false;
    }*/
    public static void main(String[] args) {
        int []arr = {3,4,4,7,8,10};
        int x = 5;
        findFloorAndCeiling(arr, x);
    }
}
