class Solution {
    class Pair{
        int d;
        int u;
        int v;

        Pair(int d, int u, int v){
            this.d = d;
            this.u = u;
            this.v = v;
        }
    };

    public boolean isValid(int i,int j, int n, int m, int[][] grid){
        if(i<0 || j<0 || i>=n || j>=m || grid[i][j] == 1)return false;

        return true;
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1)return -1;

        List<List<Integer>>dis = new ArrayList<>();
        for(int i=0;i<n;i++){
            dis.add(new ArrayList<>(Collections.nCopies(n, Integer.MAX_VALUE)));
        }

        PriorityQueue<Pair>pq = new PriorityQueue<>(
            (a,b) -> Integer.compare (a.d, b.d)
        );
        pq.add(new Pair(0,0,0));
        dis.get(0).set(0,0);

        List<Integer>x = Arrays.asList(1,-1,0,0,1,-1,1,-1);
        List<Integer>y = Arrays.asList(0,0,1,-1,1,-1,-1,1);

        while(!pq.isEmpty()){
            Pair p = pq.poll();

            int d = p.d;
            int i = p.u;
            int j = p.v;

            for(int k=0;k<8;k++){
                int ni = i+x.get(k);
                int nj = j+y.get(k);

                if(isValid(ni,nj,n,n,grid) && dis.get(ni).get(nj) > 1+ d){
                    dis.get(ni).set(nj, 1+d);
                    pq.add(new Pair(1+d,ni,nj));
                }
            }

        }
        return dis.get(n-1).get(n-1) == Integer.MAX_VALUE ? -1 : dis.get(n-1).get(n-1)+1;
    }
}