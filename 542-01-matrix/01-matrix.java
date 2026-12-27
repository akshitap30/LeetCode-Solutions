class Solution {
    class pair{
        int row;
        int col;
        int dis;
        pair(int row, int col, int dis){
            this.row = row;
            this.col = col;
            this.dis = dis;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int[][] vis = new int[n][m];
        int[][] dist = new int[n][m];
        Queue<pair> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j] == 0){
                    q.add(new pair(i, j, 0));
                    vis[i][j] = 1;
                }
                else vis[i][j] = 0;
            }
        }
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};
        while(!q.isEmpty()){
            int r = q.peek().row;
            int c = q.peek().col;
            int d = q.peek().dis;
            q.remove();
            dist[r][c] = d;
            for(int i=0;i<4;i++){
                int nrow = r + delrow[i];
                int ncol = c + delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    q.add(new pair(nrow, ncol, d + 1));
                }
            }
        }
        return dist;
    }
}