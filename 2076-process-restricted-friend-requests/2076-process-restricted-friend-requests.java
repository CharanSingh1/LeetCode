class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] result = new boolean[requests.length];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int x = find(parent, r[0]);
                int y = find(parent, r[1]);

                if ((x == pu && y == pv) || (x == pv && y == pu)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}