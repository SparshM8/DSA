import java.util.*;

class Solution {
    int[] parent;

    int find(int x) {
        return parent[x] == x ? x : (parent[x] = find(parent[x]));
    }

    void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra != rb) parent[rb] = ra;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) union(p.get(0), p.get(1));

        Map<Integer, PriorityQueue<Character>> heaps = new HashMap<>();
        for (int i = 0; i < n; i++) {
            heaps.computeIfAbsent(find(i), k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            ans.append(heaps.get(find(i)).poll());
        }
        return ans.toString();
    }
}