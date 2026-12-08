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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer>answer=new ArrayList<>();
        rightview(root,answer,0);
        return answer;
    }
    void rightview(TreeNode node,List<Integer>answer,int level)
    {
        if(node==null) return ;
        if(level==answer.size())
        {
            answer.add(node.val);
        }
        rightview(node.right,answer,level+1);
        rightview(node.left,answer,level+1);
    }
}