import java.util.Set;
import java.util.HashSet;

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
        int listLargest = head.data;
        int listSmallest = head.data;

        ListNode current = head;
        while(current != null)
        {
            if(current.data < listSmallest)
            {
                listSmallest = current.data;
            }

            if(current.data > listLargest)
            {
                listLargest = current.data;
            }
            current = current.next;
        }

        int listRange = listLargest - listSmallest;

        Set<Integer> values = new HashSet<>();
        int treeSmallest = Integer.MAX_VALUE;
        int treeLargest = Integer.MIN_VALUE;
        getTreeValues(root, values);

        for(int value : values)
        {
            if(value < treeSmallest)
            {
                treeSmallest = value;
            }

            if(value > treeLargest)
            {
                treeLargest = value;
            }
        }

        int treeRange = treeLargest - treeSmallest;

        if(listRange > treeRange)
        {
            return "list";
        }
        
        return "tree";
    }
    
    public static void getTreeValues(TreeNode root, Set<Integer> values)
    {
        if(root == null) return;

        values.add(root.data);
        getTreeValues(root.left, values);
        getTreeValues(root.right, values);
    }
}
