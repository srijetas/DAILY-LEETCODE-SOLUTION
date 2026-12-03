import java.util.*;

class Solution {
public int[] sortItems(int n, int m, int[] group, List beforeItems) {

    for (int i = 0; i < n; i++) {
        if (group[i] == -1) {
            group[i] = m++;
        }
    }
    List<Integer>[] itemGraph = new ArrayList[n];
    List<Integer>[] groupGraph = new ArrayList[m];
    for (int i = 0; i < n; i++)
        itemGraph[i] = new ArrayList<>();
    for (int i = 0; i < m; i++)
        groupGraph[i] = new ArrayList<>();
    int[] itemIndegree = new int[n];
    int[] groupIndegree = new int[m];
    for (int i = 0; i < n; i++) {
        List<Integer> list = (List<Integer>) beforeItems.get(i);
        for (int prev : list) {
            itemGraph[prev].add(i);
            itemIndegree[i]++;
            if (group[prev] != group[i]) {
                groupGraph[group[prev]].add(group[i]);
                groupIndegree[group[i]]++;
            }
        }
    }
    List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree);
    if (sortedGroups.size() != m)
        return new int[0];
    List<Integer> sortedItems = topoSort(itemGraph, itemIndegree);
    if (sortedItems.size() != n)
        return new int[0];
    List<Integer>[] groupItems = new ArrayList[m];
    for (int i = 0; i < m; i++)
        groupItems[i] = new ArrayList<>();
    for (int item : sortedItems)
        groupItems[group[item]].add(item);
    int[] ans = new int[n];
    int idx = 0;
    for (int g : sortedGroups) {
        for (int item : groupItems[g]) {
            ans[idx++] = item;
        }
    }
    return ans;
}
private List<Integer> topoSort(List<Integer>[] graph, int[] indegree) {
    Queue<Integer> q = new LinkedList<>();
    List<Integer> result = new ArrayList<>();
    for (int i = 0; i < indegree.length; i++) {
        if (indegree[i] == 0)
            q.offer(i);
    }
    while (!q.isEmpty()) {
        int node = q.poll();
        result.add(node);
        for (int next : graph[node]) {
            indegree[next]--;
            if (indegree[next] == 0)
                q.offer(next);
        }
    }
    return result;
}

}