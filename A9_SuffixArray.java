//Assignment 9
import java.util.*;

public class A9_SuffixArray {

    public static int[] buildSuffixArray(String s) {
        int n = s.length();
        int[] suffixArray = new int[n];
        int[] ranks = new int[n];
        int[] tempRanks = new int[n];
        int[] count = new int[Math.max(256, n)];


        for (int i = 0; i < n; i++) {
            ranks[i] = s.charAt(i);
            suffixArray[i] = i;
        }

        for (int length = 1; length < n; length <<= 1) {
            
            Arrays.fill(count, 0);
            for (int i = 0; i < n; i++) {
                int index = i + length < n ? ranks[i + length] : 0;
                count[index]++;
            }
            for (int i = 1; i < count.length; i++) {
                count[i] += count[i - 1];
            }
            int[] tempSA = new int[n];
            for (int i = n - 1; i >= 0; i--) {
                int index = suffixArray[i] + length < n ? ranks[suffixArray[i] + length] : 0;
                tempSA[--count[index]] = suffixArray[i];
            }

        
            Arrays.fill(count, 0);
            for (int i = 0; i < n; i++) {
                count[ranks[i]]++;
            }
            for (int i = 1; i < count.length; i++) {
                count[i] += count[i - 1];
            }
            for (int i = n - 1; i >= 0; i--) {
                int index = ranks[tempSA[i]];
                suffixArray[--count[index]] = tempSA[i];
            }

            
            tempRanks[suffixArray[0]] = 0;
            int rank = 0;
            for (int i = 1; i < n; i++) {
                int cur = suffixArray[i];
                int prev = suffixArray[i - 1];
                if (ranks[cur] != ranks[prev]
                        || (cur + length < n ? ranks[cur + length] : -1) != (prev + length < n ? ranks[prev + length] : -1)) {
                    rank++;
                }
                tempRanks[cur] = rank;
            }
        
            System.arraycopy(tempRanks, 0, ranks, 0, n);

            if (rank == n - 1) {
                break;

                    }}
        return suffixArray;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int[] suffixArray = buildSuffixArray(s);
        for (int i = 0; i < suffixArray.length; i++) {
            System.out.print(suffixArray[i] + (i == suffixArray.length - 1 ? "\n" : " "));
        }
        sc.close();
    }
}
