package com.xsy.algorithm.BackTrack;

import java.util.concurrent.ForkJoinPool;

/*
leetcode 37
独数
 */
public class UniqueNumber {

    public static void main(String[] args) {

        char[][] board = {{'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}};
        Solution14 solution14 = new Solution14();
        solution14.solveSudoku(board);


        System.out.println(board.length);
    }
}


class Solution14 {
    public void solveSudoku(char[][] board) {
        backtrack(board);
//        for (int i = 0; i < board.length; i++) {
//            for (int j = 0; j < board.length; j++) {
//                System.out.print(board[i][j] + " ");
//            }
//            System.out.println();
//        }
    }

    private boolean backtrack(char[][] board){

        for (int i = 0; i < board.length; i++) { // 行
            for (int j = 0; j < board[i].length; j++) { // 列
                if (board[i][j] == '.') {
                    for (char k = '1'; k <= '9'; k++) {   // 将1-9尝试加入

                        if( isValue(board, i, j, k)){
                            // 满足递归下一个
                            board[i][j] = k;
                            if (backtrack(board)) {
                                return true;
                            }
                            // 回溯
                            board[i][j] = '.';
                        }
                    }
                    return false;  // 1 - 9 都不满足，则返回false
                }
            }
        }
        return true;
    }


    // 判断当前数是否可以满足调降
    private boolean isValue(char[][] board, int row, int col, char value) {
        // 先判断这一行是否满足
        for (int i = 0; i < board.length; i++) {
            if( board[row][i] == value){
                return false;
            }
        }
        // 判断这一列是否满足
        for (int i = 0; i < board.length; i++) {
            if( board[i][col] == value){
                return false;
            }
        }
        // 在判断九宫格满不满足
        int startRow = (row / 3) * 3; // 行的第一个
        int startCol = (col / 3) * 3;  // 列的第一个

        for (int i = startRow; i < startRow + 3 ; i++) {
            for (int j = startCol; j < startCol + 3 ; j++) {
                if (board[i][j] == value) return false;
            }
        }
        return true;
    }
}


