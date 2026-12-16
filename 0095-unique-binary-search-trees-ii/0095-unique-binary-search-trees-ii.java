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
    /**
            [*1,2,3]
                    [2,3]
                        [3,3]
            [1,*2,3]
        [1,1]      [3,3]
    
            [1,2,*3]
         [1,2]     [3,3]
         [1]
            [2,2]
        [2]
    [1,1]
    
            [1,2,3]
    
              1
        [0,0]    [2,2]
    
              2
        [1,1]    [0,0]
    
        left  = List<TreeNode>
        right = List<TreeNode>
        
        res.add(new TreeNode(n, left(i), right(j)))
        return res
              
    
     */
    public List<TreeNode> generateTrees(int n) {
        return dfs(1, n);
    }

    private List<TreeNode> dfs(int start, int end) {
        List<TreeNode> curr = new ArrayList<>();
        if (start > end) {
            return curr;
        }
        if (start == end) {
            curr.add(new TreeNode(start));
            return curr;
        }
        for (int val = start; val <= end; val++) {
            List<TreeNode> left = dfs(start, val - 1);
            List<TreeNode> right = dfs(val + 1, end);
            if (left.size() == 0) {
                for (TreeNode r : right) {
                    curr.add(new TreeNode(val, null, r));
                }
            } else if (right.size() == 0) {
                for (TreeNode l : left) {
                    curr.add(new TreeNode(val, l, null));
                }
            } else {
                for (TreeNode l : left) {
                    for (TreeNode r : right) {
                        curr.add(new TreeNode(val, l, r));
                    }
                }
            }
        }
        return curr;
    }
}