package com.xsy.algorithm.Greedy;


/*


给定一个二叉树，我们在树的节点上安装摄像头。

节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。

计算监控树的所有节点所需的最小摄像头数量。



示例 1：



输入：[0,0,null,0,0]
输出：1
解释：如图所示，一台摄像头足以监控所有节点。
示例 2：



输入：[0,0,null,0,null,0,null,null,0]
输出：2
解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
 */
public class LeetCode_968 {

    public static void main(String[] args) {
        Solution16 solution16 = new Solution16();
        TreeNode treeNode = new TreeNode();
        treeNode.val = 0;
        treeNode.left = new TreeNode(0 );
        treeNode.left.left = new TreeNode(0);
        treeNode.left.right = new TreeNode(0);
        int i = solution16.minCameraCover(treeNode);
        System.out.println(i);


    }
}
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution16 {

    int result = 0;
    public int minCameraCover(TreeNode root) {
        int i = minCount(root);
        if ( i == 0) result++;
        return result;

    }
    /*
    0 无覆盖
    1 有摄像头
    2 有覆盖


     */
    private int minCount( TreeNode root){

        if ( root == null ){
            return 2;
        }

        int left = minCount(root.left); // 左子树的状态
        int right = minCount(root.right); // 右子树的状态
        if ( left == 0 || right == 0){
            // 当有一个没有被覆盖需要添加摄像头
            result++;
            return 1;
        }

        if ( left == 2 && right == 2 ){
            // 左右子树都被覆盖了，当前节点没有被覆盖
            return 0;
        }

        if ( left == 1 || right == 1 ){
            // 左右子树有一个有摄像头，当前节点被覆盖
            return 2;
        }
        return -1;


    }

}

/*Definition for a binary tree node.*/
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}