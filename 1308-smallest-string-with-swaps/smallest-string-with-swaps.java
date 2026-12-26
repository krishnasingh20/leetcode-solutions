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
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        DSU dsu = new DSU(n);

        for(List<Integer> pair: pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }

        HashMap<Integer, int[]> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int p = dsu.find(i);
            map.putIfAbsent(p, new int[26]);
            int[] freq = map.get(p);
            freq[s.charAt(i)-'a']++;
        }

        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < n; i++) {
            int p = dsu.find(i);
            int[] freq = map.get(p);
            for(int j = 0; j < 26; j++) {
                if(freq[j] > 0) {
                    freq[j]--;
                    ans.append((char)(j+'a'));
                    break;
                }
            }
        }

        return ans.toString();
    }
}