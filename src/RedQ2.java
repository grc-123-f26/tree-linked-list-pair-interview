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
        String str = "";
        double listAvg = getListAverage(head);
        double treeAvg = getTreeAverage(root);
        if (listAvg > treeAvg) {
            str = "list";
        } else if (listAvg < treeAvg) {
            str = "tree";
        } 
 
        return str;
    }

    private static double getListAverage(ListNode head) {
        int count = 0;
        int sum = 0;
        while (head != null) {
            sum += head.data;
            head = head.next;
            count++;
        }

        double listAvg = 1.0 * sum / count;
        return listAvg;
    }

    private static double getTreeAverage(TreeNode root) {
        int count = 0;
        int sum = 0;

        return 1.0 * getSum(root, sum) / countNodes(root, count);
    }

    private static int countNodes(TreeNode root, int count) {
        if (root == null) return count;
        count++;
        return countNodes(root.left, count) + countNodes(root.right, count) + 1;
    }

    private static int getSum(TreeNode root, int sum) {
        if (root == null) return sum;
        sum += root.data;
        return getSum(root.left, sum) + getSum(root.right, sum) + sum;
    }
}
