//Lets suppose there are 2 person one covering atlantic and one covering pacific, they both have seperate boolean arrays and marking the values as true once they have visited.
//We ahce different dfs calls one for covering the pacific boundaries and the other for atlantic.
//Once covered we will run the loop and wherever the boolean values for both the oceans are true we will add that value to answer.
class Solution {
    int[] row={-1,0,1,0};
    int[] col={0,-1,0,1};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pacific=new boolean[heights.length][heights[0].length];   
        boolean[][] atlantic=new boolean[heights.length][heights[0].length];
        //pacific-top row and first coloumn
        //atlantic-bottom row and last coloumn
        for(int j=0;j<heights[0].length;j++){
            check(heights,pacific,0,j);
        }
        for(int i=0;i<heights.length;i++){
            check(heights,pacific,i,0);
        }
        for(int j=0;j<heights[0].length;j++){
            check(heights,atlantic,heights.length-1,j);
        }
        for(int i=0;i<heights.length;i++){
            check(heights,atlantic,i,heights[0].length-1);
        }
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<heights.length;i++){
            for(int j=0;j<heights[0].length;j++){
                if(pacific[i][j] && atlantic[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }
        return ans;
    }
    private void check(int[][] heights,boolean[][] b,int i,int j){
        if(i<0 || j<0 || i>=heights.length || j>=heights[0].length || b[i][j]) return;
        b[i][j]=true;
        for(int k=0;k<4;k++){
            int nr=i+row[k];
            int nc=j+col[k];
            if(nr>=0 && nc>=0 && nr<heights.length && nc<heights[0].length && !b[nr][nc] && heights[nr][nc]>=heights[i][j]){
                check(heights,b,nr,nc);
            }
        }
    }
}
