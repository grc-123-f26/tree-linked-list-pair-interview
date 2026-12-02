public class BlueQ1 {
    /**
     * Given a reference to the root of a tree, return the sum of the leaf nodes with even values in the tree.
     * Do not include any odd or branch nodes.
     * 
     * Example:
     *   Tree:
     *            12
     *          /    \
     *         6      18
     *        / \    /  \
     *       4   8  16   20
     *      /              \
     *     3                22 
     *   Expected Answer: 46
     *   The leaf nodes are 3   8   16   22, and the even ones are 8   16   22.
     *   The sum of the even leaf nodes is 8+16+22 = 46
     *  are no even leaf nodes, return 0.
     * If the root is null, return 0.
     * If there
     * 
     * @param root the root of the tree
     * @return the sum of the even leaf nodes
     */
    public static int evenLeafSum(TreeNode root) {
        /*if null return 0 
        if doesn't have even leaf nodes then return 0;

        check if it's a leaf node or not (no left no right) -> check if it's even 
        store left leaf node even, store right leaf node even 
        return sum 
       */
        
        if (root == null) return 0;

        if (root.left == null && root.right == null) {
            if (root.data % 2 == 0) {
                return root.data;
            }
            return 0;
            
        }

        int leftEven = evenLeafSum(root.left);
        int rightEven = evenLeafSum(root.right);

        return rightEven + leftEven;
    }
}
