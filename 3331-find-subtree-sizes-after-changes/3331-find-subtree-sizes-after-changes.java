class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        int[] newParent = parent.clone();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        java.util.List<Integer>[] children = new java.util.ArrayList[n];
        for (int i = 0; i < n; i++) {
            children[i] = new java.util.ArrayList<>();
        }

        // Build the original tree
        for (int i = 1; i < n; i++) {
            children[parent[i]].add(i);
        }

        // Find the closest ancestor with the same character
        dfs(0, children, s, last, newParent);

        // Build the modified tree
        java.util.List<Integer>[] modified = new java.util.ArrayList[n];
        for (int i = 0; i < n; i++) {
            modified[i] = new java.util.ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            modified[newParent[i]].add(i);
        }

        int[] ans = new int[n];
        calculateSize(0, modified, ans);

        return ans;
    }

    private void dfs(int node, java.util.List<Integer>[] children, String s,
                    int[] last, int[] newParent) {

        int ch = s.charAt(node) - 'a';
        int previous = last[ch];

        if (previous != -1) {
            newParent[node] = previous;
        }

        last[ch] = node;

        for (int child : children[node]) {
            dfs(child, children, s, last, newParent);
        }

        last[ch] = previous;
    }

    private int calculateSize(int node, java.util.List<Integer>[] children, int[] ans) {
        ans[node] = 1;

        for (int child : children[node]) {
            ans[node] += calculateSize(child, children, ans);
        }

        return ans[node];
    }
}