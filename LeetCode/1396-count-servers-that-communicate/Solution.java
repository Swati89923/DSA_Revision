class Solution {
    public int countServers(int[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            int[] row_t=grid[i];
            for(int j=0;j<grid[0].length;j++){
                int[] col_t = new int[grid.length];

                for(int k=0;k<grid.length;k++){
                    col_t[k]=grid[k][j];
                }
                if(grid[i][j]==1 && (contain(row_t,j) || contain(col_t,i))){
                    count++;
                }
            }
           
        }
        return count;
    }

    public boolean contain(int[] arr,int index){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1 && index !=i){
                return true;
            }
        }
        return false;
    }
}