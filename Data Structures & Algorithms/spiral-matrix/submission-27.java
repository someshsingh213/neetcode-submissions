class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        List<Integer> list = new ArrayList<>();

        while(top<=bottom && left<=right){
            //move right
            for(int i = left; i<=right; i++){
                list.add(matrix[top][i]);
            }
            top++;
            //move down
            for(int i = top; i<=bottom; i++){
                list.add(matrix[i][right]);
            }
            right--;
            //move left
            if (top <= bottom) {                                               // a row is still left
        for (int i = right; i >= left; i--) list.add(matrix[bottom][i]); // left
        bottom--;
    }
    if (left <= right) {                                               // a column is still left
        for (int i = bottom; i >= top; i--) list.add(matrix[i][left]);    // up
        left++;
    }
        }

        return list;
        
    }
}
