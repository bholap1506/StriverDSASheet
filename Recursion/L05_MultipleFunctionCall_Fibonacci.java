import java.util.Arrays;


        // 0 1 1 2 3 5 8 13 21 
public class L05_MultipleFunctionCall_Fibonacci {
    
    private static int fibo(int n) {
        
        if (n == 1) return 0;
        if (n == 2) return 1;

        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args) {

        int n = 10;
        int[] fiboSeries = new int[n];
        fiboSeries[0] = 0;
        fiboSeries[1] = 1;
        for (int i = 2; i < n; i++) {
            fiboSeries[i] =fiboSeries[i-1] + fiboSeries[i-2];
        }

        Arrays.stream(fiboSeries).forEach(System.out::println);

        int nth = fibo(n);
        System.out.println(nth);
    }
}
