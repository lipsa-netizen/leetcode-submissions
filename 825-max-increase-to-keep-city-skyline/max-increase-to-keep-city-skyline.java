class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int row[]=new int[grid.length];
        int col[]=new int[grid.length];
        // for(int i=0;i<grid.length;i++){
        //     int max=0;
        //     for(int j=0;j<grid.length;j++){
        //         max=Math.max(max,grid[i][j]);
        //     }
        //     row[i]=max;
        // }
        // for(int i=0;i<grid.length;i++){
        //     int max=0;
        //     for(int j=0;j<grid.length;j++){
        //         max=Math.max(max,grid[j][i]);
        //     }
        //     col[i]=max;
        // }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                row[i]=Math.max(row[i],grid[i][j]);
                col[j]=Math.max(col[j],grid[i][j]);
            }
        }
        int sum=0;
        for(int i=0;i<grid.length;i++){
            int max=0;
            for(int j=0;j<grid.length;j++){
                sum+=Math.min(row[i],col[j])-grid[i][j];
            }
        }
        return sum;
    }
}