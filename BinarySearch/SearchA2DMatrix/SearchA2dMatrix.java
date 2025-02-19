// my attempt (O(m*log(n)))
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length - 1;

        for(int i=0; i<m; i++){
            int first = 0;
            int last = n;

            while(first<=last){
                int mid = (first+last)/2;

                if(matrix[i][mid] == target){
                    return true;
                }
                else if(matrix[i][mid]<target){
                    first = mid + 1;
                }
                else{
                    last = mid -1;;
                }
            }

        }

        return false;
    }
}