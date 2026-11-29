class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int m = requests.length;
        boolean[] ans = new boolean[m];
        UnionFind uf = new UnionFind(n);

        for (int i = 0; i < m; i++) {
            int rootU = uf.find(requests[i][0]);
            int rootV = uf.find(requests[i][1]);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean canBeFriends = true;
            for (int[] res : restrictions) {
                int rootX = uf.find(res[0]);
                int rootY = uf.find(res[1]);
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                uf.union(rootU, rootV);
                ans[i] = true;
            }
        }

        return ans;
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        public void union(int rootX, int rootY) {
            if (rootX == rootY) return;
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}
