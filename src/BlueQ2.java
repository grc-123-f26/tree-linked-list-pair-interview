import java.util.*;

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
        ListNode current = head; 
        ListNode current2 = head;

        int maxList = head.data;
        int minList = head.data; 

        while (current != null) {
            if (maxList < current.data) {
                maxList = current.data;
            }

            if (minList > current2.data) {
                minList = current2.data;
            }

            current = current.next;
        }

        int treeMax = helperTreeMax(root);
        int treeMin = helperTreeMin(root);
        

        int treeRange = treeMax - treeMin;
        int listRange = maxList - minList;

        if (treeRange > listRange) {
            return "tree";
        } else if (treeRange < listRange) {
            return "list";
        }
        return "";
    }

    private static int helperTreeMax(TreeNode root) {
        int max = root.data; 
        helperTreeMax(root.left);
        helperTreeMax(root.right);
        if (max < root.data) {
            max = root.data;
        } 

        return max;
    }
    private static int helperTreeMin(TreeNode root) {
        int min = root.data; 
        helperTreeMin(root.left);
        helperTreeMin(root.right);
        if (min > root.data) {
            min = root.data;
        }
        
        return min;
    }
}
