class Solution {
    class DSU {
        int n;
        int[] parent;
        int[] size;

        DSU(int n) {
            this.n = n;
            parent = new int[n];
            size = new int[n];
            for(int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int node) {
            if(node == parent[node]) {
                return node;
            }
            return parent[node] = find(parent[node]);
        }

        void union(int u, int v) {
            int p1 = find(u);
            int p2 = find(v);

            if(p1 == p2) {
                return;
            }

            if(size[p1] > size[p2]) {
                size[p1] += size[p2];
                parent[p2] = p1;
            }
            else {
                size[p2] += size[p1];
                parent[p1] = p2; 
            }
        }
    }
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;

        DSU dsu = new DSU(n);

        for(int[] swap: allowedSwaps) {
            dsu.union(swap[0], swap[1]);
        }

        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int p = dsu.find(i);
            map.putIfAbsent(p, new HashMap<>());
            HashMap<Integer, Integer> map1 = map.get(p);
            map1.put(source[i], map1.getOrDefault(source[i], 0)+1);
            source[i] = p;//saving the parent for future use to avoid recomputing it.
        }

        int ans = 0;

        for(int i = 0; i < n; i++) {
            HashMap<Integer, Integer> map1 = map.get(source[i]);
            int val = map1.getOrDefault(target[i], 0);
            if(val > 0) {
                if(val == 1) {
                    map1.remove(target[i]);
                }
                else {
                    map1.put(target[i], val-1);
                }
            }
            else {
                ans++;
            }
        }

        return ans;
    }
}