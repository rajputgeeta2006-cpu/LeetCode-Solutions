class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            if (u == v) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            for (int[] restriction : restrictions) {
                int a = find(parent, restriction[0]);
                int b = find(parent, restriction[1]);

                if ((a == u && b == v) || (a == v && b == u)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                union(parent, size, u, v);
                result[i] = true;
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

    private void union(int[] parent, int[] size, int u, int v) {
        if (size[u] < size[v]) {
            int temp = u;
            u = v;
            v = temp;
        }

        parent[v] = u;
        size[u] += size[v];
    }
}