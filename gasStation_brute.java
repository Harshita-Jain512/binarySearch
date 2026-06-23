public class gasStation_brute {
    public static double doMinimiseMaximum(int []arr, int k){
        int []howMany = new int [arr.length - 1];
        for(int gasStation = 1; gasStation<=k;gasStation++){
            double maxSection = -1;
             int maxIndex = -1;
             for(int i = 0;i<arr.length - 1;i++){
                double diff = arr[i+1] -  arr[i];
                double sectionLength = diff/((double)howMany[i] + 1);
                if(sectionLength > maxSection){
                    maxSection = sectionLength;
                    maxIndex = i;
                }
             }
             howMany[maxIndex]++;
        }
        double maxAns = -1;
        for(int i=0;i<arr.length - 1; i++){
            double diff = arr[i+1] - arr[i];
            double sectionLength = diff/((double)howMany[i] + 1);
            maxAns = Math.max(maxAns, sectionLength);
        }
        return maxAns;
    }
    public static void main(String[] args) {
        int [] arr = {1,13,17,23};
        int k = 5;
        System.out.println(doMinimiseMaximum(arr, k));
    }
}
