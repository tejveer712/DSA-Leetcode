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

    public boolean fun(TreeNode root1, TreeNode root2){

        if(root1 == null && root2 == null){
            return true;
        }

        if(root1 == null || root2 == null){
            return false;
        }

        if(root1.val != root2.val){
            return false;
        }

        boolean r1 = fun(root1.left, root2.right);

        boolean r2 = fun(root1.right, root2.left);

        return r1 && r2;
    }

    public boolean isSymmetric(TreeNode root) {
        return fun(root.left, root.right);
    }
}

/*
====================================================
REVISION NOTES
====================================================

Pattern:
Recursion / Binary Tree DFS

Key Idea:
A tree is symmetric if its left and right subtrees
are mirror images of each other.

Algorithm:
1. Compare left and right subtrees.
2. If both nodes are null, return true.
3. If only one is null, return false.
4. If values differ, return false.
5. Compare opposite children:
   a. left.left with right.right
   b. left.right with right.left
6. Return result1 && result2.

Invariant:
Every recursive call compares two nodes
that should be mirror images.

Time Complexity: O(N)
Space Complexity: O(H)

Pattern Recognition:
When a problem asks whether a tree is a mirror
image or symmetric, think recursive DFS.

Common Mistakes:
1. Comparing corresponding children instead of
   opposite children.
2. Forgetting the null root check.
3. Using OR instead of AND.
4. Forgetting structural comparison.

One-line Takeaway:
Symmetric Tree = Compare Opposite Children Recursively.
====================================================
*/