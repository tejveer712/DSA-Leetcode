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

    // Recursively inverts the binary tree.
    public void fun(TreeNode root) {

        // Base case: Nothing to invert if node is null.
        if (root == null) {
            return;
        }

        // Swap left and right child references.
        // Entire subtrees move along with their references.
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Recursively invert the left subtree.
        fun(root.left);

        // Recursively invert the right subtree.
        fun(root.right);
    }

    public TreeNode invertTree(TreeNode root) {

        // Modify the existing tree and return its root.
        fun(root);

        return root;
    }
}

/*
====================================================
REVISION NOTES
====================================================

Pattern:
Recursion / Binary Tree DFS

Key Idea:
Invert a binary tree by swapping the left and right
children of every node.

Algorithm:
1. Base case: If root == null, return.
2. Swap left and right child references.
3. Recursively invert the left subtree.
4. Recursively invert the right subtree.
5. Return the original root after inversion.

Important Invariant:
Every visited node must have its left and right
subtrees swapped.

Why swap before recursion?
- Child references point to entire subtrees.
- Swapping references moves the complete subtrees.
- Recursion then inverts their internal structures.

Time Complexity: O(N)
- Every node is visited exactly once.

Space Complexity: O(H)
- Recursive call stack.
- H = height of the tree.
- Worst case: O(N) for a skewed tree.
- Balanced tree: O(log N).

Pattern Recognition:
When a problem asks to:
- Mirror a binary tree.
- Reverse left and right children.
- Modify a tree recursively.

Think Binary Tree DFS.

Common Mistakes:
1. Forgetting the null base case.
2. Swapping only node values instead of references.
3. Forgetting recursive calls on both subtrees.
4. Returning a void helper method from a TreeNode method.
5. Creating a new tree unnecessarily.

One-line Takeaway:
Invert Tree = Swap Left and Right + Recurse on Both Subtrees.
====================================================
*/
