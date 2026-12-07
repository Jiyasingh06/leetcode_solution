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
class Solution {
    int maxsum;
    public int maxPathSum(TreeNode root) {
        maxsum=Integer.MIN_VALUE;
        solve(root);
        return maxsum;
    }

    public int solve(TreeNode root)
    {
        if(root==null) return 0;
        int l=solve(root.left);
        int r=solve(root.right);

        int case_1=l+r+root.val;
        int case_2=Math.max(l,r)+root.val;
        int case_3=root.val;

       maxsum = Math.max(maxsum, Math.max(case_1, Math.max(case_2, case_3)));


        return Math.max(case_2,case_3);

    }
}