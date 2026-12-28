package dsa.t09_trees;

import static dsa.t09_trees.InvertTree.invert;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class InvertTreeTest {

    @Test
    void twoFullLevels() {
        assertEquals(TreeNode.toList(TreeNode.of(4, 7, 2, null, null, 3, 1)), TreeNode.toList(invert(TreeNode.of(4, 2, 7, 1, 3))));
    }

    @Test
    void oneChild() {
        assertEquals(TreeNode.toList(TreeNode.of(1, null, 2)), TreeNode.toList(invert(TreeNode.of(1, 2))));
    }

    @Test
    void longBranch() {
        assertEquals(TreeNode.toList(TreeNode.of(1, null, 2, null, 3)), TreeNode.toList(invert(TreeNode.of(1, 2, null, 3))));
    }

    @Test
    void onlyTheRoot() {
        assertEquals(TreeNode.toList(TreeNode.of(1)), TreeNode.toList(invert(TreeNode.of(1))));
    }

    @Test
    void emptyTree() {
        assertNull(invert(null));
    }
}
