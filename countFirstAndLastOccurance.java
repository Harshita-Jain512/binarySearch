public class countFirstAndLastOccurance{
    public static void doCount(int [] arr, int ele){
        int count = 0;
        for(int i = 0;i<arr.length; i++){
            if(arr[i] == ele){
                count ++;
            }
        }
        System.out.println(count);
    }
    public static void main(String args[]){
        int [] arr = {2,2,3,3,3,3,3,4};
        int ele = 3;
        doCount(arr, ele);
    }
}