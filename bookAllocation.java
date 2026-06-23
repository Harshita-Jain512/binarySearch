public class bookAllocation {
    public static int maximum(int []arr){
        int largest = arr[0];
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static int sum(int []arr){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static int countStudent(int []arr, int pages){
        int student = 1;
        int noOfPages = 0;
        for(int i = 0;i<arr.length;i++){
            if(noOfPages + arr[i]<=pages){
               noOfPages+= arr[i];
            }else{
                student++;
                noOfPages = arr[i];
            }
        }
        return student;
    }
    public static int findMinSumAllocation(int []arr, int m){
        int low = maximum(arr);
        int high = sum(arr);
        for(int pages = low; pages<=high;pages++){
            if(countStudent(arr, pages) == m){
                return pages;
            }
        }
        return low;

    }
    public static void main(String[] args) {
        int arr[] = {25, 46, 28, 49, 24};
        int m = 4;
        findMinSumAllocation(arr, m);
        System.out.println(findMinSumAllocation(arr, m));
    }
}
