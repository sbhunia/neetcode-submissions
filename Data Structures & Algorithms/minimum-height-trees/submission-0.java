class Solution {

    List<Integer>[] adjList;
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        adjList = (List<Integer>[]) new ArrayList[n];
        //put empty adjacency list to the map
        for(int i=0; i<n; i++)
            adjList[i] =  new ArrayList<>();
        
        //add the edges to the adjacency list of respective nodes
        for(int[] edge : edges){
            adjList[edge[0]].add(edge[1]);
            adjList[edge[1]].add(edge[0]);
        }

        int[] radious = new int[n];
        int minRad = n;
        for(int v=0; v<n; v++){
            radious[v] = dfs(v, new HashSet<>());
            minRad = Math.min(minRad, radious[v]);
        }
        List<Integer> result = new ArrayList<>();
        for(int i=0; i<n; i++)
            if(radious[i] == minRad)
                result.add(i);
        return result;          
    }
    int dfs(int v, Set<Integer> visited){
        if(visited.contains(v))
            return 0;
        visited.add(v);
        int radious = 1;
        for(int u: adjList[v]){
            radious = Math.max(radious, 1+dfs(u, visited));
        }
        visited.remove(v);
        return radious;
    }

}