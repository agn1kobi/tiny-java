package dsa.t09_trees;

import static dsa.t09_trees.MaxDepth.maxDepth;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MaxDepthTest {

    @Test
    void threeLevels() {
        assertEquals(3, maxDepth(TreeNode.of(3, 9, 20, null, null, 15)));
    }

    @Test
    void onlyTheRoot() {
        assertEquals(1, maxDepth(TreeNode.of(1)));
    }

    @Test
    void emptyTree() {
        assertEquals(0, maxDepth(null));
    }

    @Test
    void leftSideIsDeeper() {
        assertEquals(3, maxDepth(TreeNode.of(1, 2, 3, 4)));
    }

    @Test
    void oneLongBranch() {
        assertEquals(4, maxDepth(TreeNode.of(1, null, 2, null, 3, null, 4)));
    }
}
