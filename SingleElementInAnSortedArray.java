public class SingleElementInAnSortedArray {
    public static int findSingleElement(int [] arr){
        for(int i = 0;i<arr.length;i++){
            if(arr[i]!=arr[i+1] &&  arr[i]!=arr[i-1]){
              return arr[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int []arr = {1,1,2,3,3,4,4,8,8};
        System.out.println(findSingleElement(arr));
    }
}
