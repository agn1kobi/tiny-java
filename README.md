# Tiny Java

Ten tiny problems. The tests are written and you write the code. You need Java 17 or newer.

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
