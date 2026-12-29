public class L03_Parameterized_And_functional {

    // Parameterized: Pass the accumulated answer to the next recursive call. 
    public static int sumPara(int n, int sum) {

        if (n < 1) return sum;

        return sumPara(n-1, sum+n);
    }

    // Functional: Let recursive calls calculate and return the answer.
    public static int sumFun(int n) {

        if (n < 1) return 0;

        return n + sumFun(n-1);
    }

    public static void main(String[] args) {
        int n = 10;

        int ans1 = sumPara(n, 0);
        System.out.println(ans1);

        int ans2 = sumFun(n);
        System.out.println(ans2);

        int fact1 = factPara(6, 1);
        System.out.println(fact1);

        int fact2 = factFun(6);
        System.out.println(fact2);
        
    }

    // Parameterized: Pass the accumulated answer to the next recursive call. 
    public static int factPara(int n, int fact) {

        if (n == 1) return fact;

        return factPara(n-1, fact * n);
    }

    // Functional: Let recursive calls calculate and return the answer.
    public static int factFun(int n) {

        if (n == 1) return 1;

        return n * factFun(n-1);
    }
}
