class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        //find the row
        int top = 0;
        int bottom = matrix.length - 1;
        int mid = 0;
        while(top<=bottom){
            mid = top + (bottom - top)/2;
            if(target>= matrix[mid][0] && target <= matrix[mid][matrix[mid].length - 1]){
                break;
            } else if (target < matrix[mid][0]) {
                bottom = mid - 1;
            } else {
                top = mid + 1;
            }
        }

        //find the exact target
        int l = 0;
        int r = matrix[mid].length - 1;
        int m = 0;
        while(l<=r){
            m = l + (r-l)/2;
            if(target == matrix[mid][m]){
                return true;
            } else if(target > matrix[mid][m]){
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        return false;
    }
}
