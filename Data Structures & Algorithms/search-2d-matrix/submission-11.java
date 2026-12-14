class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l_row = 0;
        int r_row = matrix.length - 1;
        int mid_row = l_row + ((r_row - l_row)/2);
        int row = -1;

        while(l_row<=r_row){
            mid_row = l_row + ((r_row - l_row)/2);
            if(target>=matrix[mid_row][0] && target<=matrix[mid_row][matrix[0].length-1]){
                row = mid_row;
                break;
            } else if (target>=matrix[mid_row][matrix[0].length-1]){
                l_row = mid_row+1;
            } else {
                r_row = mid_row-1;
            }

        }

        if(row == -1) {
            return false;
        }



        int l_col = 0;
        int r_col = matrix[0].length - 1;
        int mid_col = l_col + ((r_col - l_col)/2);

        while(l_col<=r_col){
            mid_col = l_col + ((r_col - l_col)/2);
            if(target == matrix[row][mid_col]){
                return true;
            } else if(target>matrix[row][mid_col]){
                l_col = mid_col + 1;
            } else {
                r_col = mid_col - 1;
            }
        }

return false;

    }
}
