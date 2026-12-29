package dsa.t03_two_pointers;

/*
 * [medium] Which two walls hold the most water?
 *
 * heights[i] is the height of the wall at position i. Pick two walls.
 * The water between them is as high as the shorter wall, and as wide as the distance
 * between them. Return the largest amount of water. There are at least two walls.
 *
 *   [1, 8, 6, 2, 5, 4, 8, 3, 7]  gives 49  (heights 8 and 7, distance 7)
 *   [1, 1]                       gives 1
 *
 * When it is green: can you do it in one pass?
 */
public class ContainerWithMostWater {

    // Given ___, I need to find ___, so I will ___.

    private static int area(int height, int distance) {
        return height * distance;
    }

    public static int maxWater(int[] heights) {

        int maxArea = 0;
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            int area = area(Math.min(heights[left], heights[right]), right - left);
            if (heights[left] > heights[right]) {
                right--;
            } else {
                left++;
            }

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
