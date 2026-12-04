public class BlueQ2 {
    /**
     * Returns which has a higher range: a given linked list or a given tree.
     * The range of a data structure is the difference between its highest
     * value and its lowest value.
     * 
     * Returns "list" if the list has a higher range and "tree" if the tree has
     * a higher range. You can assume there will not be a tie, and neither head
     * nor root will be null.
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
     *   Expected Answer: "list"
     * 
     * Explanation:
     *   The largest number in the list is 21 and -2 is the smallest.
     *   Thus the range of the list is 21 - -2 = 23
     *   The largest number in the tree is 18, and 4 is the smallest.
     *   Thus the range of the tree is 18 - 4 = 14
     *   23 is bigger than 14, so the list has the bigger range.
     *    
     * 
     * @param head the head of the list
     * @param root the root of the tree
     * @return "list" if the list has a bigger range, "tree" otherwise
     */
    public static String biggerRange(ListNode head, TreeNode root) {
        String str = "";

        if (getListRange(head) > getTreeRange(root)) {
            return "list";
        } else if (getListRange(head) < getTreeRange(root)) {
            return "tree";
        }

        return "tie; not expected";
    }

    private static int getListRange(ListNode head) {
        int smallestNum = Integer.MAX_VALUE;
        int largestNum = Integer.MIN_VALUE;
        ListNode current = head;

        while (current != null) {
            if (largestNum < current.data) {
                largestNum = current.data;
            }

            if (smallestNum > current.data) {
                smallestNum = current.data;
            }

            current = current.next;
        }

        return largestNum - smallestNum;
    }

    private static int getTreeRange(TreeNode root) {
        return traverse(root);
    }

    private static int traverse(TreeNode root) {
        int smallestNum = Integer.MAX_VALUE;
        int largestNum = Integer.MIN_VALUE;

        return getLargestNum(root, largestNum) - getSmallestNum(root, smallestNum);
    }

    private static int getLargestNum(TreeNode root, int largestNum) {
        if (root == null) return largestNum;

        int leftNum = getLargestNum(root.left, largestNum);
        int rightNum = getLargestNum(root.right, largestNum);

        if (largestNum < root.data) {
            largestNum = root.data;
        }

        if (root.left != null) {
            if (largestNum < leftNum) {
                largestNum = leftNum;
            }
        }

        if (root.right != null) {
            if (largestNum < rightNum) {
                largestNum = rightNum;
            }
        }

        return largestNum;
    }

    private static int getSmallestNum(TreeNode root, int smallestNum) {
        if (root == null) return smallestNum;

        int leftNum = getSmallestNum(root.left, smallestNum);
        int rightNum = getSmallestNum(root.right, smallestNum);

        if (smallestNum > root.data) {
            smallestNum = root.data;
        }

        if (root.left != null) {
            if (smallestNum > leftNum) {
                smallestNum = leftNum;
            }
        }

        if (root.right != null) {
            if (smallestNum > rightNum) {
                smallestNum = rightNum;
            }
        }

        return smallestNum;
    }
}
