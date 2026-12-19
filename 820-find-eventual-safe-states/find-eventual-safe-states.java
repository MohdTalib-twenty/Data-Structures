class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>>adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        List<Integer> in= new ArrayList<>(Collections.nCopies(n, 0));

        for(int i=0;i<n;i++){
            for(int j=0;j<graph[i].length;j++){
                int u = i, v = graph[i][j];
                adj.get(v).add(u);
                int x = in.get(u);
                in.set(u, 1+x);
            }
        }
   

        Queue<Integer>q = new ArrayDeque<>();

        for(int i=0;i<n;i++){
            if(in.get(i) == 0){
                q.offer(i);
            }
        }



        List<Integer>res = new ArrayList<>();
        while(!q.isEmpty()){
            int u = q.poll();
            res.add(u);
            for(int v : adj.get(u)){
                int i = in.get(v);
                in.set(v, i-1);
                if(in.get(v) == 0){
                    q.offer(v);
                }
            }
        }
        Collections.sort(res);
        return res;


    }
}