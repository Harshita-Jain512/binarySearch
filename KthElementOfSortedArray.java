public class KthElementOfSortedArray {
    public static int findKthElement(int []arr,int []arr2, int k){
        int cnt=0;
        int i = 0;
        int j = 0;
        int ele = -1;
        while(i <= arr.length && j <=arr2.length){
            if(arr[i]<arr[j]){
                if(cnt == k-1) ele = arr[i];
                cnt++;
                i++;
            }else{
                if(cnt == k-1) ele = arr[j];
                    cnt++;
                    j++;
                }
            }
            while(i<arr.length){
                if(cnt == k-1) ele=arr[i];
                cnt++;
                i++;
            }
            while(j<arr2.length){
                if(cnt == k-1) ele = arr[j];
                cnt++;
                j++;
            }
            return ele;
        }
    public static void main(String args[]){
        int []arr = {2,3,6,7,9};
        int []arr2 = {1,4,8,10};
        int k = 5;
        System.out.println(findKthElement(arr, arr2, k));
    }
}
