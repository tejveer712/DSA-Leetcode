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

    public List<List<Integer>> levelOrder(TreeNode root) {

        // Queue follows FIFO (First In, First Out).
        // It helps us process nodes level by level.
        Queue<TreeNode> line = new ArrayDeque<>();

        // Stores the final answer.
        // Each inner list represents one level of the tree.
        List<List<Integer>> res = new ArrayList<>();

        // Edge case: If the tree is empty, return an empty list.
        if (root == null) {
            return res;
        }

        // Start BFS by adding the root node to the Queue.
        line.offer(root);

        // Continue until all nodes have been processed.
        while (!line.isEmpty()) {

            // Capture the number of nodes at the current level.
            // Important: This size must remain fixed for this level.
            int levelSize = line.size();

            // Temporary list to store values of the current level.
            List<Integer> temp = new ArrayList<>(levelSize);

            // Process only the nodes belonging to the current level.
            while (levelSize > 0) {

                levelSize--;

                // Retrieve and remove the front node from the Queue.
                TreeNode t = line.poll();

                // Add the current node's value to this level's list.
                temp.add(t.val);

                // Add the left child to the Queue if it exists.
                if (t.left != null) {
                    line.offer(t.left);
                }

                // Add the right child to the Queue if it exists.
                if (t.right != null) {
                    line.offer(t.right);
                }
            }

            // Current level is completely processed.
            // Add its list to the final result.
            res.add(temp);
        }

        return res;
    }
}

/*
====================================================
REVISION NOTES
====================================================

Pattern:
BFS (Breadth First Search) - Level Order Traversal

Key Idea:
Use a Queue (FIFO) to process tree nodes level by level.

Algorithm:
1. Initialize an empty Queue and result list.
2. Handle the edge case where root == null.
3. Add root to the Queue.
4. While Queue is not empty:
   a. Store the current Queue size in levelSize.
   b. Create a temporary list for the current level.
   c. Process exactly levelSize nodes:
      - Remove the front node from Queue.
      - Add its value to the temporary list.
      - Add its left child if it exists.
      - Add its right child if it exists.
   d. Add the completed temporary list to result.
5. Return result.

Important Invariant:
At the beginning of each outer while iteration,
the Queue contains exactly the nodes belonging
to the current level.

Why capture levelSize?
Newly discovered children are added to the Queue
while processing the current level.

Capturing the size ensures these children are
processed in the NEXT iteration, not the current one.

Time Complexity: O(N)
- Every node is inserted and removed from the Queue once.
- Every node is visited exactly once.

Space Complexity:
- O(N) auxiliary space in the worst case for the Queue.
- O(N) space for storing the output.
- O(N) total space including the result.

Pattern Recognition:
Look for BFS when a problem asks for:
- Level-wise tree traversal.
- Nodes grouped by depth.
- Minimum number of edges in an unweighted graph.
- Shortest path in an unweighted graph.

Common Mistakes:
1. Forgetting the null root check.
2. Using DFS instead of BFS for level grouping.
3. Not capturing Queue size before processing a level.
4. Adding the temporary list inside the inner loop.
5. Using peek() without removing the node.
6. Using while(levelSize--) in Java.
   Java requires a boolean condition.

One-line Takeaway:
Queue + Fixed Level Size = Level Order Traversal.
====================================================
*/
