package dsa.t09_trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* Already done for you: one node of a binary tree, with helpers the tests use. */
public class TreeNode {

    public int value;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int value) {
        this.value = value;
    }

    /*
     * Builds a tree from its values, level by level, left to right. null means "no child here".
     * TreeNode.of(1, 2, 3, null, 4) is a root 1 with children 2 and 3, where 2 has a right child 4.
     */
    public static TreeNode of(Integer... values) {
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> parents = new LinkedList<>();
        parents.add(root);
        int i = 1;
        while (i < values.length) {
            TreeNode parent = parents.remove();
            if (values[i] != null) {
                parent.left = new TreeNode(values[i]);
                parents.add(parent.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                parent.right = new TreeNode(values[i]);
                parents.add(parent.right);
            }
            i++;
        }
        return root;
    }

    /* The opposite of TreeNode.of: every value level by level, with null for a missing child. */
    public static List<Integer> toList(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        Queue<TreeNode> nodes = new LinkedList<>();
        nodes.add(root);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.remove();
            values.add(node == null ? null : node.value);
            if (node != null) {
                nodes.add(node.left);
                nodes.add(node.right);
            }
        }
        return values;
    }
}
