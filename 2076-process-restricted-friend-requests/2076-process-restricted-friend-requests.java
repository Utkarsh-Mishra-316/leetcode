class Solution {
    private int[] parent;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootX = find(requests[i][0]);
            int rootY = find(requests[i][1]);

            if (rootX == rootY) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;
            for (int[] res : restrictions) {
                int rootU = find(res[0]);
                int rootV = find(res[1]);

                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[rootX] = rootY;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}