
public class A10_CoprimeCount {

    public static int eulerTotient(int N) {
        int result = N; 

        for (int p = 2; p * p <= N; p++) {
            if (N % p == 0) {
                while (N % p == 0) {
                    N /= p;
                }
                result -= result / p;
            }
        }

        if (N > 1) {
            result -= result / N;
        }

        return result;
    }

    public static void main(String[] args) {
        int N = 36;
        int coprimeCount = eulerTotient(N);
        System.out.println("Count of numbers coprime with " + N + " from 1 to " + N + " is: " + coprimeCount);
    }
}
