class Solution {
    public List<List<String>> solveNQueens(int n) {
        String[][] board = new String[n][n];
        HashSet<Integer> col = new HashSet<>();
        HashSet<Integer> dia = new HashSet<>();
        HashSet<Integer> cdia = new HashSet<>();

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], ".");
        }

        

        List<List<String>> list = new ArrayList<>();
        backtrack(0, board, col, dia, cdia, list);

        return list;

    }

    public void backtrack(int row, String[][] board, HashSet<Integer> col, HashSet<Integer> dia, HashSet<Integer> cdia,  List<List<String>> list) {

        if (row == board.length){
            List<String> str = new ArrayList<>();

            
            for(int i = 0; i<board.length; i++){
                String s = "";
                for(int j = 0; j<board.length; j++){
                   s = s + board[i][j];
                }
                str.add(s);
            }
            System.out.println(str);
            list.add(str);
            System.out.println(Arrays.deepToString(board));
            
            
            }

        if (row >= board.length)
            return;

        
        for (int i = 0; i < board.length; i++) {
            if (board[row][i] == "Q" || col.contains(i) || dia.contains(row + i) || cdia.contains(row - i))
                continue;

            else {
                board[row][i] = "Q";
                col.add(i);
                dia.add(row + i);
                cdia.add(row - i);

                backtrack(row + 1, board, col, dia, cdia, list);

                board[row][i] = ".";
                col.remove(i);
                dia.remove(row + i);
                cdia.remove(row - i);

            }

        }
    }

}