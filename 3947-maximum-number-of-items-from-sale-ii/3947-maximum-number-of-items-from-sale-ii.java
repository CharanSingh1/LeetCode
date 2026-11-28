import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;
        int minP = Integer.MAX_VALUE;

        for (int[] item : items) {
            maxF = Math.max(maxF, item[0]);
            minP = Math.min(minP, item[1]);
        }

        // Count items having each factor
        int[] freq = new int[maxF + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Count how many other items can be received for free
        int[] gain = new int[maxF + 1];

        for (int i = 1; i <= maxF; i++) {
            for (int j = i; j <= maxF; j += i) {
                gain[i] += freq[j];
            }
            gain[i]--; // Exclude the item itself
        }

        // Sort by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long ans = 0;

        // Buy boosted copies (each gives 2 total items)
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            // A boosted purchase costing >= 2 * minP is not worthwhile
            if (price >= 2L * minP) {
                break;
            }

            if (gain[factor] <= 0) {
                continue;
            }

            long take = Math.min(gain[factor], remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        // Spend remaining budget on the cheapest item
        ans += remaining / minP;

        return (int) ans;
    }
}