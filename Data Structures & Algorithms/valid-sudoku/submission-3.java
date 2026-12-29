class Solution {

     HashMap<Integer, Set<Integer>> rowMap = new HashMap<>();
     HashMap<Integer, Set<Integer>> colMap = new HashMap<>();
     HashMap<String, Set<Integer>> gridMap = new HashMap<>();

    public boolean isValidSudoku(char[][] board) {

        for(int i = 0; i < 9; i ++)
        {
            for(int j = 0; j < 9; j++)
            {
                if(board[i][j] == '.')
                    continue;

                int currNum = board[i][j] - '0';
                System.out.println("currNum = " + currNum);

                if(!(currNum >= 1 && currNum <= 9))
                    return false;
                
                if(!addAndValidate(i, j, currNum))
                    return false;
            }
        }
        return true;
    }

    public boolean addAndValidate(int i, int j, int currNum)
    {
        String grid = (i/3) + "-" + (j/3);
        
        Set<Integer> curRowSet = rowMap.getOrDefault(i, new HashSet<Integer>());
        Set<Integer> curColSet = colMap.getOrDefault(j, new HashSet<Integer>());
        Set<Integer> curGridSet = gridMap.getOrDefault(grid, new HashSet<Integer>());

        if(curRowSet.contains(currNum))
            return false;
        
        if(curColSet.contains(currNum))
            return false;
        
        if(curGridSet.contains(currNum))
            return false;
        
        //push to respective maps
        curRowSet.add(currNum);
        rowMap.put(i, curRowSet);

        curColSet.add(currNum);
        colMap.put(j, curColSet);

        curGridSet.add(currNum);
        gridMap.put(grid, curGridSet);

        return true;
    }
}
