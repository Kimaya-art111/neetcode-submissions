class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows= new HashSet[9];
        HashSet<Character>[] cols= new HashSet[9];
        HashSet<Character>[] boxes= new HashSet[9];

        for(int i=0; i<9; i++)
        {
           rows[i]= new HashSet<>();
            cols[i]= new HashSet<>();
            boxes[i]= new HashSet<>();
        }

        for(int i=0; i<9;i++)
        {
            for(int j=0; j<9; j++)
            {
                char value= board[i][j];

                if (value=='.')
                {
                    continue;
                }

                int boxNo= (i/3)*3+(j/3);

                if(rows[i].contains(value)){
                    return false;
                }

                else if(cols[j].contains(value))
                {
                    return false;
                }

                else if(boxes[boxNo].contains(value)){
                    return false;
                }

                rows[i].add(value);
                cols[j].add(value);
                boxes[boxNo].add(value);
            }
        }
        return true;
    }
}
