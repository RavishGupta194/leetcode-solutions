
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int total = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = total++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[total];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < total; i++)
            groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[total];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topo(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topo(groupGraph, groupIndegree, total);

        if (itemOrder.size() != n || groupOrder.size() != total)
            return new int[0];

        List<Integer>[] list = new ArrayList[total];

        for (int i = 0; i < total; i++)
            list[i] = new ArrayList<>();

        for (int item : itemOrder)
            list[group[item]].add(item);

        int[] ans = new int[n];
        int k = 0;

        for (int g : groupOrder) {
            for (int item : list[g]) {
                ans[k++] = item;
            }
        }

        return ans;
    }

    List<Integer> topo(List<Integer>[] graph, int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return ans;
    }
}
