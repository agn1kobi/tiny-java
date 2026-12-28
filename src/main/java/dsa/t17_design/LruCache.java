package dsa.t17_design;

/*
 * [medium] Build a cache that forgets what you haven't used for the longest time.
 *
 * It holds at most capacity items (at least 1).
 *   get(key)         returns the value, or -1 if the key isn't there
 *   put(key, value)  stores or replaces the value. If the cache is now too full,
 *                    remove the item that was used longest ago.
 * Both get and put count as using an item.
 *
 *   capacity 2: put(1, 1), put(2, 2), get(1) gives 1, put(3, 3) removes 2, get(2) gives -1
 *
 * First make it green any way you like. Then: can get and put both take the same short time,
 * however full the cache is?
 */
public class LruCache {

    // Given ___, I need to keep track of ___, so I will store ___.

    public LruCache(int capacity) {
        throw new UnsupportedOperationException("Not solved yet");
    }

    public int get(int key) {
        throw new UnsupportedOperationException("Not solved yet");
    }

    public void put(int key, int value) {
        throw new UnsupportedOperationException("Not solved yet");
    }
}
