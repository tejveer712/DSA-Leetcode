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

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        // Queue follows FIFO (First In, First Out).
        // Used to process nodes level by level.
        Queue<TreeNode> line = new ArrayDeque<>();

        // Stores the final result.
        // Each inner list represents one level.
        List<List<Integer>> res = new ArrayList<>();

        // 1 = Left to Right
        // 0 = Right to Left
        int leftToRight = 1;

        // Edge case: Empty tree.
        if (root == null) {
            return res;
        }

        // Start BFS with the root node.
        line.offer(root);

        // Continue until all nodes are processed.
        while (!line.isEmpty()) {

            // Capture the number of nodes at the current level.
            int levelSize = line.size();

            // Prepopulate the list with placeholders.
            // This allows us to update values using set(index, value).
            List<Integer> temp = new ArrayList<>(
                Collections.nCopies(levelSize, 0)
            );

            // Pointers to control insertion positions.
            int first = 0;
            int last = levelSize - 1;

            // Process only the nodes belonging to this level.
            while (levelSize > 0) {

                levelSize--;

                // Remove the front node from the Queue.
                TreeNode t = line.poll();

                // Alternate insertion direction for each level.
                if (leftToRight == 1) {

                    // Insert value from left to right.
                    temp.set(first, t.val);
                    first++;

                } else {

                    // Insert value from right to left.
                    temp.set(last, t.val);
                    last--;
                }

                // Add left child to Queue if it exists.
                if (t.left != null) {
                    line.offer(t.left);
                }

                // Add right child to Queue if it exists.
                if (t.right != null) {
                    line.offer(t.right);
                }
            }

            // Toggle direction for the next level.
            // 1 becomes 0, and 0 becomes 1.
            leftToRight = 1 - leftToRight;

            // Add the completed level to the final result.
            res.add(temp);
        }

        return res;
    }
}

/*
====================================================
REVISION NOTES
====================================================
Example:

new ArrayList<>(4);
  -> Size = 0 (only capacity is 4)

new ArrayList<>(Collections.nCopies(4, 0));
  -> Size = 4 ([0, 0, 0, 0])

Why used in Zigzag Traversal?
- We need predefined indices (first and last).
- temp.set(index, value) replaces existing elements.
- Without initialization, set() throws IndexOutOfBoundsException.

Remember:
ArrayList capacity != ArrayList size.

Takeaway:
Use Collections.nCopies() when you need a
pre-sized list with actual placeholder elements.


Pattern:
BFS (Breadth First Search) + Level Order Traversal

Key Idea:
Use a Queue to visit nodes level by level.
Use two pointers (first and last) to alternate
the insertion direction of values at each level.

Algorithm:
1. Initialize Queue and result list.
2. Handle the edge case: root == null.
3. Add root to Queue.
4. Initialize direction flag:
   leftToRight = 1.

5. While Queue is not empty:

   a. Capture current level size.
      levelSize = queue.size()

   b. Create a temporary list containing
      levelSize placeholders using Collections.nCopies().

   c. Initialize two pointers:
      first = 0
      last = levelSize - 1

   d. Process exactly levelSize nodes:

      - Remove front node from Queue.
      - If leftToRight == 1:
          temp.set(first, node.val)
          first++

      - Otherwise:
          temp.set(last, node.val)
          last--

      - Add left child to Queue if present.
      - Add right child to Queue if present.

   e. Toggle direction:
      leftToRight = 1 - leftToRight

   f. Add completed level to result.

6. Return result.

Important Invariant:
At the beginning of every outer iteration,
the Queue contains nodes of the current level.

The temporary list has exactly levelSize positions.
Each processed node fills exactly one position.

Time Complexity: O(N)
- Every node is visited exactly once.
- Each node is inserted and removed from Queue once.

Space Complexity:
- O(N) for Queue in the worst case.
- O(N) for the result list.
- O(N) total auxiliary space including output.

Pattern Recognition:
When a problem asks for:
- Level-wise traversal.
- Alternating left-to-right and right-to-left.
- Zigzag or spiral traversal of a binary tree.

Think BFS + Queue + Direction Flag.

Common Mistakes:
1. Forgetting the null root check.
2. Using DFS instead of BFS for level grouping.
3. Not capturing levelSize before processing a level.
4. Changing child insertion order based on direction.
5. Using add(index, value) instead of set(index, value)
   when updating an already initialized list.
6. Forgetting to toggle the direction after each level.
7. Assuming ArrayList capacity means it has elements.

One-line Takeaway:
BFS + Fixed Level Size + Alternating Index Pointers
= Zigzag Level Order Traversal.
====================================================
*/
