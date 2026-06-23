public class findSqrt {
    public static void main(String[] args) {
        int n = 35;
        int i =  1;
        while(i * i <= n){
            i++;
        }
        System.out.println(i - 1);
    }
}
