import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int gCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = gCount++;
        }

        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<>());
        for (int i = 0; i < gCount; i++) groupAdj.add(new ArrayList<>());

        int[] itemDeg = new int[n];
        int[] groupDeg = new int[gCount];

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemDeg[curr]++;
                if (group[prev] != group[curr]) {
                    groupAdj.get(group[prev]).add(group[curr]);
                    groupDeg[group[curr]]++;
                }
            }
        }

        List<Integer> itemsOrder = topo(itemAdj, itemDeg, n);
        List<Integer> groupsOrder = topo(groupAdj, groupDeg, gCount);
        if (itemsOrder.size() != n || groupsOrder.size() != gCount) return new int[0];

        Map<Integer, List<Integer>> buckets = new HashMap<>();
        for (int g = 0; g < gCount; g++) buckets.put(g, new ArrayList<>());
        for (int item : itemsOrder) buckets.get(group[item]).add(item);

        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupsOrder) {
            for (int item : buckets.get(g)) ans[idx++] = item;
        }
        return ans;
    }

    private List<Integer> topo(List<List<Integer>> adj, int[] deg, int size) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (deg[i] == 0) q.offer(i);
        }
        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);
            for (int v : adj.get(u)) {
                if (--deg[v] == 0) q.offer(v);
            }
        }
        return res;
    }
}