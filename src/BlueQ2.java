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
        //return what has the biggerRange (not biggest number!)
    // ===== LIST's RANGE ===== //
        //find smallest & largest values
        if(head == null) {return null;}
        ListNode current = head;
        int smallest = head.data;
        int largest = head.data;
        while (current != null) {
            if (current.data < smallest) {
                smallest = current.data;
            }
            if (current.data > largest) {
                largest = current.data;
            }
            current = current.next;
        } // get the range of the given list
        int listRange = largest - smallest;
        //get range of tree
        int treeRange = largestTreeNode(root) - smallestTreeNode(root);
        if (treeRange > listRange) {return "tree";}
        else {return "list";}
    }

    private static int smallestTreeNode(TreeNode root) {
    // ===== TREE's RANGE ===== //
        if (root == null) {return Integer.MAX_VALUE;}
        int smallestTNode = root.data;

        int left = smallestTreeNode(root.left);
        int right = smallestTreeNode(root.right);
        if (left < smallestTNode) {
            smallestTNode = left;
        } 
        if (right < smallestTNode) {
            smallestTNode = right;
        }
        return smallestTNode;
    }
    private static int largestTreeNode(TreeNode root) {
        if (root == null) {return Integer.MIN_VALUE;}
        int largestTNode = root.data;

        int left = largestTreeNode(root.left);
        int right = largestTreeNode(root.right);
        if (largestTNode < left) {
            largestTNode = left;
        } 
        if(largestTNode < right) {
            largestTNode = right;
        }
        return largestTNode;
    }

}
