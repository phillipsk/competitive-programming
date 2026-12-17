# External Practice Platforms, Curated Problems & GitHub Links

Use this reference alongside the local Kotlin module to build browser-editor speed and cover external matrix/simulation drills.

---

## 1. Platform Comparison (Free vs. Monthly Paid)

| Platform | Free Tier | Paid Tier | Kotlin & Feedback | Recommended Role in GCA Prep |
|---|---|---|---|---|
| **[CodeSignal Learn](https://codesignal.com/learn)** | Basic modules + sample GCA editor | ~$24.99/mo (`Cosmo+`) | Dedicated **Kotlin** tracks + **Cosmo** line-by-line AI tutor | **#1 pick if paying for 1 month.** Uses the exact same browser Monaco IDE and hidden-test grading style as official GCAs. |
| **[LeetCode](https://leetcode.com)** | Standard Q1–Q4 problems + submission runner | ~$35/mo (Premium) | Full Kotlin support; Premium adds debugger & AI assistant | **Best free companion** for Q3 2D Matrix & Q4 HashMap/Prefix/BFS drills. Free tier is sufficient for GCA. |
| **[NeetCode](https://neetcode.io)** | NeetCode 150 roadmap + video walkthroughs | ~$119/yr (Pro) | Video walkthroughs for every problem | **Use free tier only** for quick pattern refreshers (Arrays/Hashing, Sliding Window, Intervals, Binary Search). |
| **[HackerRank](https://www.hackerrank.com/interview/preparation-kits)** | 1-Week / 1-Month Prep Kits | Free | Kotlin supported, stdin/stdout boilerplate | **Secondary.** Function signatures & 2D matrix simulation style on CodeSignal differ from HackerRank stdin/stdout tasks. |

### Official Assessment Rules Reference
- [CodeSignal General Coding Assessment (GCA) Rules and Setup](https://support.codesignal.com/hc/en-us/articles/360051960134-General-Coding-Assessment-GCA-Rules-and-Setup)

### Recommended CodeSignal Learn Kotlin Paths
1. *Fundamental Coding Interview Prep with Kotlin*
2. *Kotlin Coding Practice for Technical Interviews*
3. *Advanced Coding Interview Preparation with Kotlin*

---

## 2. Curated LeetCode Drills Mapped to GCA Slots

### Q2 / String & Canonical Keys
- [Group Anagrams](https://leetcode.com/problems/group-anagrams/) — canonical sorted keys / frequency signatures

### Q3 / 2D Matrix & Stateful Simulation (High Priority)
- [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) — boundary shrinking & direction vectors
- [Rotate Image](https://leetcode.com/problems/rotate-image/) — transpose + row reverse / `(r, c) -> (c, n - 1 - r)`
- [Diagonal Traverse](https://leetcode.com/problems/diagonal-traverse/) — `r + c` anti-diagonal traversal & direction flips
- [Toeplitz Matrix](https://leetcode.com/problems/toeplitz-matrix/) — `r - c` diagonal invariant check

### Q4 / HashMaps, Prefix Sums, Sliding Window, Intervals & Grid BFS
- [Pairs of Songs With Total Durations Divisible by 60](https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/) — modulo complement counting
- [Equal Row and Column Pairs](https://leetcode.com/problems/equal-row-and-column-pairs/) — row/column key hashing
- [Contiguous Array](https://leetcode.com/problems/contiguous-array/) — prefix sum balance + first-seen index map
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) — prefix sum frequency map
- [Merge Intervals](https://leetcode.com/problems/merge-intervals/) — sort by start + linear merge
- [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) — sliding window
- [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) — multi-source grid BFS with `ArrayDeque`

---

## 3. Public GitHub Repositories for Extra Pattern Study

- [Leader-board/OA-and-Interviews](https://github.com/Leader-board/OA-and-Interviews) — OA structure & LeetCode pattern mappings
- [kah-ve/codesignal](https://github.com/kah-ve/codesignal) — Arcade & interview practice solutions (arrays, matrices, hash tables, graphs)
- [HamzaSahinn/CodeSignal-Solutions](https://github.com/HamzaSahinn/CodeSignal-Solutions) — CodeSignal problem solutions
- [amshrestha2020/CodeSignal](https://github.com/amshrestha2020/CodeSignal) — Core, Intro, and Interview Practice sections
- [cyber-eternal/CodeSignal-Solutions](https://github.com/cyber-eternal/CodeSignal-Solutions) — Multi-language CodeSignal solutions
- [shubhamgss/CodeSignal-Solutions](https://github.com/shubhamgss/CodeSignal-Solutions) — Community CodeSignal archive solutions
- [nahuelcastro/CodeSignal_Solutions](https://github.com/nahuelcastro/CodeSignal_Solutions) — Additional CodeSignal solutions

---

## 4. Sibling Modules in This Repository

- [`../codility-kotlin`](../codility-kotlin) — 18 Kotlin lessons (prefix sums, counting elements, sorting, stacks, leader)
- [`../HackerRank`](../HackerRank) — 25 Kotlin/Java warmup & 1-Week Prep Kit solutions (including `CodeSignalRamp.kt`)
- [`../leetcode-kotlin`](../leetcode-kotlin) — 26 Kotlin solutions across arrays, backtracking, binary trees, and heaps
