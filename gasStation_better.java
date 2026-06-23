import java.util.PriorityQueue;

public class gasStation_better {
    public static class pair{
        double first;
        int second;
        pair(double first, int second){
            this.first = first;
            this.second = second;
        }
    }
    public static double doMinimiseMaximum(int[]arr, int k){
        int [] howMany = new int[arr.length - 1];
        PriorityQueue<pair>pq = new PriorityQueue<>((a,b) -> Double.compare(b.first, a.first));
        for(int i = 0;i<arr.length - 1; i++){
            pq.add(new pair(arr[i+1] - arr[i], i));
        }
        for(int gasStation = 1; gasStation<=k; gasStation++){
            pair maxSection=pq.poll();
            int maxidx = maxSection.second;
            howMany[maxidx]++;
            double diff = arr[maxidx+1] - arr[maxidx];
            double sectionLength = diff/(double)(howMany[maxidx] + 1);
            pq.add(new pair(sectionLength, maxidx));
        }
         return pq.peek().first;
    }
    public static void main(String[] args) {
        int [] arr = {1,13,17,23};
        int k = 5;
        System.out.println(doMinimiseMaximum(arr, k));
    }
}
