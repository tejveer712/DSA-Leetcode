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

    // Recursively checks whether two trees are identical.
    public boolean fun(TreeNode root1, TreeNode root2) {

        // Base case 1: Both nodes are null.
        // Both trees have reached the end at this position.
        // Therefore, they match.
        if (root1 == null && root2 == null) {
            return true;
        }

        // Base case 2: Only one node is null.
        // Tree structures are different.
        if (root1 == null || root2 == null) {
            return false;
        }

        // Base case 3: Both nodes exist, but values differ.
        if (root1.val != root2.val) {
            return false;
        }

        // Recursively compare corresponding left subtrees.
        boolean left = fun(root1.left, root2.left);

        // Recursively compare corresponding right subtrees.
        boolean right = fun(root1.right, root2.right);

        // Both left and right subtrees must be identical.
        return left && right;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {

        // Start recursive comparison from the root nodes.
        return fun(p, q);
    }
}

/*
====================================================
REVISION NOTES
====================================================

Pattern:
Recursion / Binary Tree DFS

Key Idea:
Two binary trees are identical if:
1. Their structures are identical.
2. Corresponding nodes have equal values.

Algorithm:
1. If both nodes are null, return true.
2. If exactly one node is null, return false.
3. If node values differ, return false.
4. Recursively compare left subtrees.
5. Recursively compare right subtrees.
6. Return left && right.

Base Cases:
- Both null       -> true
- One null        -> false
- Different value -> false

Invariant:
At every recursive call, we compare corresponding
positions in both trees.

Time Complexity: O(N)
- Every node is visited at most once.
- N represents the number of nodes in the smaller tree,
  with traversal stopping early on mismatches.

Space Complexity: O(H)
- H is the height of the tree.
- Recursive call stack.
- Worst case: O(N) for a skewed tree.
- Balanced tree: O(log N).

Pattern Recognition:
When comparing two trees for:
- Structural equality.
- Identical node values.
- Corresponding subtree properties.

Think recursive DFS.

Common Mistakes:
1. Returning true when both nodes are non-null.
2. Forgetting the both-null condition.
3. Checking only node values but not structure.
4. Comparing left subtree of one tree with right
   subtree of another.
5. Forgetting that BOTH subtrees must match.

One-line Takeaway:
Same Tree = Same Structure + Same Values.
====================================================
*/
