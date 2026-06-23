public class FirstAndLastOccurance {
    public static void findFirstAndLastOccurance(int []nums, int target){
        int start = -1;
        int end = -1;
        for(int i = 0;i<nums.length-1; i++){
            int count = 0;
            if(nums[i] == target){
                start = i;
                count++
            }
            
        }
    }
    public static void main(String[] args) {
        int []nums = {5,7,7,8,8,8,10};
        int target = 8;
        findFirstAndLastOccurance(nums, target);
    }
}
