//My Attempt

class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        //traverse each element by row
        //board[0][0] > board[0][1] > board[0][2] > board[0,3] .... board[0,9]
        for (int i=0; i<9; i++){
            Map<Character, Character> map = new HashMap<>();
            for(int j=0; j<9; j++){
                if(map.containsKey(board[i][j])) return false;
                if(board[i][j]!='.') map.put(board[i][j], null);
            }
        }

        //traverse each element by row
        //board[0][0]
        //board[1][0]
        //board[2][0]
        //.
        //.
        //.
         //board[9][0]
        for (int i=0; i<9; i++){
            Map<Character, Character> map = new HashMap<>();
            for(int j=0; j<9; j++){
                if(map.containsKey(board[j][i])) return false;
                if(board[j][i]!='.') map.put(board[j][i], null);
            }
        }

        //traverse each submatrix
        for(int row=0; row<9; row+=3){
            for(int col=0; col<9; col+=3){
                Set<Character> setMap = new HashSet<>();
                for(int i=0; i<3; i++){
                    for(int j=0; j<3; j++){
                        if(setMap.contains(board[row+i][col+j])) return false;
                        if(board[row+i][col+j]!='.') setMap.add(board[row+i][col+j]);
                    }
                }
            }
        }


        return true;
    }
}