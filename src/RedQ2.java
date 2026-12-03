public class RedQ2 {
    /**
     * Returns which has a higher average value: a given linked list or a given tree.
     * 
     * Example:
     *   List:
     *      7 -> 8 -> -2 -> 9 -> 21
     *   Tree:
     *            12
     *          /    \
     *         6      18
     *        / \    /  
     *       4   8  16  
     *   Expected Answer: "tree"
     * 
     *  Explanation:
     *   The average of the list is (7+8+-2+9+21)/5 = 8.6
     *   The average of the tree is (12+6+4+8+18+16)/6 ≈ 10.67
     *   The tree has the bigger average.
     * 
     * You can assume that both the list and the tree are non-null.
     * 
     * You can assume that the differences in averages will be large enough that
     * floating rounding error will not be an issue and that there will not be a tie.
     * 
     * @param head the head of the linked list
     * @param root the root of the tree
     * @return "list" if the list has a bigger average, "tree" if the tree has a bigger average
     */
    public static String biggerAverage(ListNode head, TreeNode root) {
        ListNode current = head;
        int listCount = 0;
        int listSum = 0;
        while (current != null) {
            listCount ++;
            listSum += current.data;
            current = current.next;
        }
        double listAvg = listSum / listCount;

        double treetotal = treeSum(root);
        double treeCount = treeCount(root);

        double treeAvg = treetotal / treeCount;

        String tree = "tree";
        String list = "list";

        if (treeAvg > listAvg) return tree;
        if (listAvg > treeAvg) return list;
        return null;
    }

    public static double treeSum(TreeNode node){
        if (node == null) return 0;
        double leftsum = treeSum(node.left);
        double rightsum = treeSum(node.right);
        
        double sum = leftsum + rightsum + node.data;
        return sum;
    }

    public static double treeCount(TreeNode node){
        if (node == null) return 0;
        double leftcount = treeCount(node.left);
        double rightcount = treeCount(node.right);

        return leftcount + rightcount + 1;
        
        
    }
}
