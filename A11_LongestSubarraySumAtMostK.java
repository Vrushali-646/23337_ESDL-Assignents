
public class A11_LongestSubarraySumAtMostK {

    public static int longestSubarray(int[] arr, int K) {
        int start = 0, sum = 0, maxLength = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            while (sum > K) {
                sum -= arr[start];
                start++;
            }

            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int K = 7;

        int result = longestSubarray(arr, K);
        System.out.println("Length of longest subarray with sum <= " + K + " is: " + result);
    }
}
