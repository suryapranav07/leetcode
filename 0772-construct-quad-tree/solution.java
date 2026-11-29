/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    private Node build(int[][] grid,int row, int col, int len){
        if(uniform(grid,row,col,len)){
            return new Node(grid[row][col]==1,true);
        }
        int half=len/2;
        Node tleft=build(grid,row,col,half);
        Node tright=build(grid,row,col+half,half);
        Node bleft=build(grid,row+half,col,half);
        Node bright=build(grid,row+half,col+half,half);
        return new Node(true,false,tleft,tright,bleft,bright);
    }
    private boolean uniform(int[][] grid, int row, int col, int len){
        int val=grid[row][col];
        for(int i=row;i<row+len;i++){
            for(int j=col;j<col+len;j++){
                if(grid[i][j]!=val){
                    return false;
                }
            }
        }
        return true;
    }
    public Node construct(int[][] grid) {
        return build(grid,0,0,grid.length);
    }
}
