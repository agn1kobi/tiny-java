package dsa.t09_trees;

import static dsa.t09_trees.LevelOrder.levelOrder;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class LevelOrderTest {

    @Test
    void threeLevels() {
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)), levelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)));
    }

    @Test
    void childrenOfDifferentParents() {
        assertEquals(List.of(List.of(1), List.of(2, 3), List.of(4, 5)), levelOrder(TreeNode.of(1, 2, 3, 4, null, null, 5)));
    }

    @Test
    void oneLongBranch() {
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), levelOrder(TreeNode.of(1, 2, null, 3)));
    }

    @Test
    void onlyTheRoot() {
        assertEquals(List.of(List.of(1)), levelOrder(TreeNode.of(1)));
    }

    @Test
    void emptyTree() {
        assertEquals(List.of(), levelOrder(null));
    }
}
