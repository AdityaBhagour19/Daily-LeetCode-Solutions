class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;

        int cap = 1;
        while (cap < 4 * m) cap <<= 1;
        int mask = cap - 1;
        int[] keyOf = new int[cap];
        int[] idOf = new int[cap];
        boolean[] used = new boolean[cap];
        int k = 0;
        int[] from = new int[m], to = new int[m];
        for (int i = 0; i < m; i++) {
            for (int side = 0; side < 2; side++) {
                int v = pairs[i][side];
                int h = (v * 0x9E3779B1) >>> 7 & mask;
                while (used[h] && keyOf[h] != v) h = (h + 1) & mask;
                if (!used[h]) {
                    used[h] = true;
                    keyOf[h] = v;
                    idOf[h] = k++;
                }
                if (side == 0) from[i] = idOf[h];
                else to[i] = idOf[h];
            }
        }

        int[] out = new int[k + 1], in = new int[k];
        for (int i = 0; i < m; i++) {
            out[from[i] + 1]++;
            in[to[i]]++;
        }
        int start = from[0];
        for (int v = 0; v < k; v++) {
            if (out[v + 1] - in[v] == 1) start = v;    
        }
        for (int v = 1; v <= k; v++) out[v] += out[v - 1];
        int[] adj = new int[m];
        int[] ptr = new int[k];
        for (int v = 0; v < k; v++) ptr[v] = out[v];
        for (int i = 0; i < m; i++) adj[ptr[from[i]]++] = i;
        for (int v = 0; v < k; v++) ptr[v] = out[v];

        // iterative Hierholzer: edges come out in reverse order
        int[] nodeStack = new int[m + 1], edgeStack = new int[m + 1];
        int sp = 0, w = m;
        int[][] res = new int[m][];
        nodeStack[0] = start;
        edgeStack[0] = -1;
        sp = 1;
        while (sp > 0) {
            int v = nodeStack[sp - 1];
            if (ptr[v] < out[v + 1]) {
                int e = adj[ptr[v]++];
                nodeStack[sp] = to[e];
                edgeStack[sp] = e;
                sp++;
            } else {
                sp--;
                if (edgeStack[sp] >= 0) res[--w] = pairs[edgeStack[sp]];
            }
        }
        return res;
    }
}