class Solution { 
    public java.util.List<Integer> toggleLightBulbs(java.util.List<Integer> bulbs) { 
        boolean[] on = new boolean[101]; 
        for (int b : bulbs) on[b] = !on[b]; 
        java.util.List<Integer> ans = new java.util.ArrayList<>(); 
        for (int i = 1; i <= 100; i++) 
            if (on[i]) ans.add(i); 
            return ans; 
    } 
}