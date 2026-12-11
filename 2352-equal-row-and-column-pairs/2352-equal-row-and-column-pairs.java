import java.util.Arrays;
class Solution {
    public int equalPairs(int[][] grid) {
        int count=0;

        for(int r=0; r<grid.length; r++){
            for(int c=0; c<grid[r].length;c++){
                boolean isEqual = true;

                for(int i=0; i<grid[r].length; i++){
                    if(grid[r][i] != grid[i][c]){
                        isEqual = false;
                        break;
                    }
                }

                if(isEqual){
                    count++;
                }
            }
        }
        return count;
    }
}