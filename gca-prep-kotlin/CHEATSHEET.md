# Kotlin Zero-AI Muscle-Memory Cheat Sheet

Keep these idioms sharp so you never stall on syntax in a proctored browser Monaco editor without AI completion.

---

## 1. Primitive 1D / 2D Arrays & Overflow Guards

```kotlin
// Fast, unboxed primitive arrays (avoid MutableList<Int> in tight Q4 loops)
val counts = IntArray(26)
val seen = BooleanArray(n)
val grid = Array(rows) { IntArray(cols) }
val board = Array(rows) { CharArray(cols) { '.' } }

// Pair counts N*(N-1)/2 and large prefix sums exceed Int.MAX_VALUE (~2.14e9)!
var ans = 0L
ans += freq.getOrDefault(target, 0)

// Safe non-negative modulo in Kotlin (since -3 % 5 == -3)
val mod = ((x % k) + k) % k
```

---

## 2. Strings, Characters & `buildString`

```kotlin
val sb = StringBuilder()
sb.append('a')

val normalized = buildString {
    for (ch in s) {
        if (ch.isLetterOrDigit()) append(ch.lowercaseChar())
    }
}

val bucket = ch - 'a' // 0..25 for lowercase ASCII
```

---

## 3. `HashMap`, Frequency Counting & Custom Sorting

```kotlin
// Frequency map
val freq = HashMap<Int, Int>()
for (x in nums) {
    freq[x] = freq.getOrDefault(x, 0) + 1
}

// Grouping by canonical key
val groups = HashMap<String, MutableList<String>>()
for (word in words) {
    val key = word.toCharArray().sorted().joinToString("")
    groups.getOrPut(key) { mutableListOf() }.add(word)
}

// Custom sorting: intervals by start asc, then end desc
intervals.sortWith(compareBy<IntArray> { it[0] }.thenByDescending { it[1] })

// Multi-key sort on immutable data
val ordered = items.sortedWith(compareBy({ it.score }, { it.name }))
```

---

## 4. `ArrayDeque` (Queue / Stack) & `PriorityQueue` (Min / Max Heap)

```kotlin
import java.util.PriorityQueue

// Kotlin stdlib ArrayDeque requires NO import
val queue = ArrayDeque<Pair<Int, Int>>()
queue.addLast(0 to 0)
while (queue.isNotEmpty()) {
    val (r, c) = queue.removeFirst() // FIFO Queue (use removeLast() for LIFO Stack)
}

// Min-Heap (smallest at peek/poll)
val minHeap = PriorityQueue<Int>()

// Max-Heap (NEVER use { a, b -> b - a } because subtraction can overflow!)
val maxHeap = PriorityQueue<Int>(compareByDescending { it })

// Heap of IntArray [priority, node]
val pq = PriorityQueue<IntArray>(compareBy { it[0] })
```

---

## 5. Q3 Matrix Simulation Kit

```kotlin
val rows = matrix.size
val cols = matrix[0].size
fun inBounds(r: Int, c: Int) = r in 0 until rows && c in 0 until cols

// 4-directional clockwise: Right, Down, Left, Up (turn clockwise: d = (d + 1) % 4)
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)

// 8-directional neighbors
val dr8 = intArrayOf(-1, -1, -1, 0, 0, 1, 1, 1)
val dc8 = intArrayOf(-1, 0, 1, -1, 1, -1, 0, 1)

// 90-degree clockwise rotation of NxN matrix: (r, c) -> (c, n - 1 - r)
// Or in-place: transpose (swap [r][c] with [c][r] for c > r) then reverse each row

// Diagonal invariants:
// Main diagonals (\): r - c is constant
// Anti-diagonals (/): r + c is constant

// Gravity drop down per column (respecting '*' obstacles)
for (c in 0 until cols) {
    var writeRow = rows - 1
    for (r in rows - 1 downTo 0) {
        when (grid[r][c]) {
            '*' -> writeRow = r - 1
            '#' -> {
                grid[r][c] = '.'
                grid[writeRow][c] = '#'
                writeRow--
            }
        }
    }
}
```

---

## 6. Q4 Optimization Templates

```kotlin
// A) Prefix Sum + HashMap — O(N)
fun countSubarraySum(nums: IntArray, k: Int): Int {
    val seen = HashMap<Long, Int>()
    seen[0L] = 1
    var prefix = 0L
    var count = 0
    for (x in nums) {
        prefix += x
        count += seen.getOrDefault(prefix - k, 0)
        seen[prefix] = seen.getOrDefault(prefix, 0) + 1
    }
    return count
}

// B) Variable Sliding Window — O(N)
var left = 0
var best = 0
for (right in nums.indices) {
    // add nums[right] to state
    while (/* window violates constraint */ false) {
        // remove nums[left] from state
        left++
    }
    best = maxOf(best, right - left + 1)
}

// C) Binary Search on Monotonic Answer (max feasible length) — O(N log Range)
var lo = 1L
var hi = maxVal.toLong()
var ans = 0L
while (lo <= hi) {
    val mid = lo + (hi - lo) / 2
    if (canAchieve(mid)) {
        ans = mid
        lo = mid + 1
    } else {
        hi = mid - 1
    }
}
```
