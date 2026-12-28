# Tiny Java

The tests are written and you write the code. You need Java 17 or newer.

- `tiny`: ten tiny problems, to warm up.
- `dsa`: 51 problems, three for each type of DSA problem.

## How to solve one

1. Open `src/main/java/tiny/P01ContainsWord.java` and read the comment at the top.
2. Fill in the sentence: "Given ___, I need to find ___, so I will ___."
3. Replace the `throw` line with your code.
4. Run that problem's tests:

   ```
   ./mvnw test -Dtest=P01ContainsWordTest
   ```

   On Windows, use `mvnw.cmd` instead of `./mvnw`. In an IDE, open the matching
   test file and click the run arrow. The first run downloads Maven and JUnit.

5. When it's green, move on to the next number.

Every test fails until you solve its problem, so run one problem at a time.
Problems 9 and 10 build on problem 6.

If you're stuck, run Claude Code in this folder and say where you stopped.
`CLAUDE.md` tells it to give you hints, not the answer.

## The DSA set

The types are in a suggested order, friendliest first. Do the two easy ones, then the medium one.
If a medium one won't budge, go on to the next type and come back later.

| Type | Easy | Medium |
|---|---|---|
| [Arrays and hashing](src/main/java/dsa/t01_arrays_hashing) | `TwoSum`, `ContainsDuplicate` | `GroupAnagrams` |
| [Strings](src/main/java/dsa/t02_strings) | `ValidAnagram`, `LongestCommonPrefix` | `StringToInteger` |
| [Two pointers](src/main/java/dsa/t03_two_pointers) | `ValidPalindrome`, `SquaresOfSortedArray` | `ContainerWithMostWater` |
| [Stacks](src/main/java/dsa/t04_stacks) | `ValidParentheses`, `QueueWithTwoStacks` | `DailyTemperatures` |
| [Linked lists](src/main/java/dsa/t05_linked_lists) | `ReverseList`, `MergeSortedLists` | `RemoveNthFromEnd` |
| [Binary search](src/main/java/dsa/t06_binary_search) | `BinarySearch`, `SearchInsertPosition` | `SearchRotatedArray` |
| [Sliding window](src/main/java/dsa/t07_sliding_window) | `MaxSumOfK`, `NearbyDuplicate` | `LongestUniqueSubstring` |
| [Sorting](src/main/java/dsa/t08_sorting) | `MergeSortedArrays`, `CountingSort` | `MergeSort` |
| [Trees](src/main/java/dsa/t09_trees) | `MaxDepth`, `InvertTree` | `LevelOrder` |
| [Heaps](src/main/java/dsa/t10_heaps) | `KthLargest`, `LastStoneWeight` | `TopKFrequent` |
| [Bits and maths](src/main/java/dsa/t11_bits_math) | `SingleNumber`, `HappyNumber` | `Power` |
| [Greedy](src/main/java/dsa/t12_greedy) | `AssignCookies`, `LemonadeChange` | `GasStation` |
| [Graphs](src/main/java/dsa/t13_graphs) | `FloodFill`, `PathExists` | `NumberOfIslands` |
| [Backtracking](src/main/java/dsa/t14_backtracking) | `BinaryStrings`, `Subsets` | `CombinationSum` |
| [Dynamic programming, 1D](src/main/java/dsa/t15_dp_1d) | `ClimbingStairs`, `MinCostClimbingStairs` | `HouseRobber` |
| [Dynamic programming, 2D](src/main/java/dsa/t16_dp_2d) | `PascalsTriangle`, `UniquePaths` | `LongestCommonSubsequence` |
| [Design](src/main/java/dsa/t17_design) | `ParkingSystem`, `SimpleHashMap` | `LruCache` |

Run one problem with `./mvnw test -Dtest=TwoSumTest`, or a whole type with
`./mvnw test -Dtest='dsa/t01*/*'`.

`ListNode` and `TreeNode` are already written for you.
