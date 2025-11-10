package com.xsy.algorithm.BackTrack;

import java.util.ArrayList;
import java.util.List;

public class NQueen {
    public static void main(String[] args) {
        Solution13 solution13 = new Solution13();
        System.out.println(solution13.solveNQueens(3));
    }
}

/*

按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。

n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。

每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。


 */


class Solution13 {
    private List<List<String>> superList = new ArrayList<>();
    private List<String> list = new ArrayList<>();
    int[][] arr;
    public List<List<String>> solveNQueens(int n) {
        arr = new int[n][n];
        if( n > 1 && n < 4){
            for (int i = 0; i < n; i++) {
                ToList(i,n);
            }
            superList.add(new ArrayList<>(list));
            return superList;
        }

        backTrack(n, 0);
        return superList;
    }


    private void backTrack(int n, int row) {

        if( row == n) {
            superList.add(new ArrayList<>(list));
            return;
        }
        for (int i = 0; i < n; i++) {
            // row 行   i 列     n  数组大小
            if (isNQueen(row, i, n)) {
                arr[row][i] = 1;
                ToList(row, n);
                backTrack(n, row + 1);
                arr[row][i] = 0;
                list.remove(list.size() - 1);
            }
        }

    }
    private boolean isNQueen(int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if( arr[i][col] == 1){
                // 同一列出现返回
                return false;
            }
        }
        for (int i = row - 1 , j = col - 1; i >= 0 && j >= 0 ; i--,j--) {
            if(arr[i][j] == 1){
                return false;
            }
        }
        for (int i = row - 1 , j = col + 1; i >= 0 && j < n ; i--,j++) {
            if(arr[i][j] == 1){
                return false;
            }
        }

        /*for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if( arr[i][j] == 1){
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if( arr[i][j] == 1){
            }
        }*/
        return true;
    }



    private void ToList(int row , int n){
        String str = "";
        for (int i = 0; i < n; i++) {
            if(arr[row][i] == 1 ){
                str += "Q";
            }else {
                str += ".";
            }
        }
        list.add(str);
    }
}
