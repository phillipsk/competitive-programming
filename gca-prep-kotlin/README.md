# General Coding Assessment (GCA) — Kotlin Prep Module

A portable, self-contained Kotlin/JUnit 5 practice module tailored for timed 70-minute, 4-task General Coding Assessments (GCAs) in a browser IDE with **zero AI assistance**.

---

## Quick Links

- **Kotlin Zero-AI Cheat Sheet:** [CHEATSHEET.md](CHEATSHEET.md)
- **External Practice Platforms & GitHub Links:** [PRACTICE_RESOURCES.md](PRACTICE_RESOURCES.md)
- **Verify All Reference Solutions:** `./gradlew test`
- **Run Your Own Practice Implementations:** `./gradlew practiceTest`

---

## 1. Timed 4-Task GCA Strategy & Scoring Reality

### Scale & Target Benchmark
- **Modern Scoring Scale:** **200–600** (note: older forum posts quoting 300–850 or 750+ are obsolete).
- **Competitive Bar:** Aim for **500–550+**. Solving only Q1 + Q2 plus minor partial credit typically lands in the low-to-mid 400s. Solving **3 of 4 cleanly** (especially **Q1 + Q2 + Q4** + partial or full **Q3**) reliably clears senior/experienced technical screens.
- **Global Cooldown Rule:** Standardized GCA platforms generally cap certified attempts at **2 attempts per 30 days** and **3 attempts per 180 days**, with scores portable across invitations. Treat every official attempt seriously.

### Question Archetypes & Time Budget (70 Minutes Total)

| Task | Target Time | Difficulty | Dominant Patterns | Tactical Rule |
|---|---|---|---|---|
| **Q1** | 5–7 min | Easy | Single-pass array scan, neighbor checks, basic strings, counting | Write the cleanest `O(N)` pass immediately; verify empty and size-1 inputs. |
| **Q2** | 10–13 min | Easy–Med | Alternating streaks, token/string parsing, two pointers, simple maps | Watch 0-index boundaries. Finish Q1 + Q2 combined in under 20 minutes. |
| **Q3** | 20–25 min | Med (Wordy) | 2D matrix traversal, gravity collapse, diagonals, stateful simulation | **Primary time-sink trap.** Read examples first, extract `inBounds`/direction helpers, do not sink 35+ minutes here. |
| **Q4** | 25–30 min | Med–Hard Opt | HashMap pair counting, Prefix Sum + Map, Sliding Window, Intervals, Binary Search on Answer, Grid BFS (DP is rarely tested) | Submit a working brute-force fallback early only if stuck to capture partial credit, then optimize to `O(N)` or `O(N log N)`. |

### Adaptive Pacing Playbook (`Q1 -> Q2 -> Q4 -> Q3`)
Candidate post-mortems consistently highlight one fatal mistake: spending 35–40 minutes debugging edge cases on a wordy **Q3** 2D simulation and leaving **Q4** blank.
1. **0:00 – 0:03:** Briefly scan all four prompts so you know what Q3 and Q4 are asking.
2. **0:03 – 0:18:** Solve and submit **Q1** and **Q2** cleanly.
3. **0:18 – 0:22:** Compare **Q3** vs **Q4**. If Q3 is a multi-paragraph matrix simulation and Q4 is a crisp HashMap, Prefix Sum, Sliding Window, or Binary Search optimization, **solve Q4 first** while fresh.
4. **0:22 – 0:45:** Lock down **Q4** (watch for `Int` overflow—use `Long` for pair counts and prefix sums!).
5. **0:45 – 1:10:** Execute **Q3** methodically using small helper functions. Multiple submissions are permitted; only your highest-scoring submission per task counts.

---

## 2. Browser IDE & Proctoring Realities

- **Environment:** Runs inside a **proctored browser-based Monaco IDE** (VS Code engine), not a local desktop IDE. Full-screen sharing, webcam, microphone, single-monitor enforcement, and government photo ID verification are standard.
- **What Is Built In:** Standard **non-AI syntax highlighting, hover signatures, and basic language autocomplete** are active in the browser editor.
- **Strictly Prohibited:** External IDEs, GitHub Copilot, ChatGPT/LLMs, or searching for problem logic/solutions. Quick official language syntax lookups are generally allowed, though minimizing tab-switching reduces automated focus-loss flags.
- **Pre-Flight Checklist Before Launching an Official Link:**
  1. Turn **VPN off** completely.
  2. Disconnect any **secondary monitors**.
  3. Quit all AI tools, chat apps, and local IDEs.
  4. Keep a **government photo ID** and scratch paper (when permitted by the pre-test screen) on your desk.

### Hidden Test Case Traps to Watch in Kotlin
1. **`Int` Overflow:** Pair counts up to $N(N-1)/2$ (for $N = 10^5$) exceed `Int.MAX_VALUE`. Always accumulate pair counts and large sums in `Long` (`0L`).
2. **Negative Modulo:** In Kotlin, `-3 % 5 == -3`. Always normalize remainders via `((x % k) + k) % k` or `Math.floorMod(x, k)`.
3. **Boxing Overhead:** On tight `Q4` constraints ($N \ge 10^5$), prefer primitive `IntArray` / `CharArray` / `LongArray` over boxed `MutableList<Int>` inside hot loops.
4. **Boundary Inputs:** Empty arrays/strings, single-element arrays, all-identical elements, and `k <= 0` or `k > n`.

---

## 3. How to Use This Module Without Spoilers

Each problem lives in its own package with two adjacent files in `src/main/kotlin/...` and two corresponding test suites in `src/test/kotlin/...`:

1. **Open ONLY `<Name>Problem.kt`** first. Read the prompt, constraints, and examples, then implement `solve(...)` with AI autocomplete turned **off**.
2. **Test your implementation** with Gradle:
   ```bash
   cd gca-prep-kotlin
   ./gradlew practiceTest --tests "*NeighborPeaksProblemTest"
   ```
3. **Open `<Name>Solution.kt` adjacent to it** only when you are finished or stuck. Every solution file contains **three permutations** with short complexity & trade-off notes in the comments:
   - `practical(...)` — clear, direct first-pass logic
   - `idiomatic(...)` — concise Kotlin standard-library style
   - `optimal(...)` — best asymptotic time/space complexity & allocation efficiency
4. **Try a sibling problem fresh:** Every domain has **3 related problems**, so if you peek at one solution, immediately attempt the next sibling in that domain from scratch.

---

## 4. Problem Index (5 Domains · 15 Problems)

### Domain 1 — Arrays, Alternating Runs & String Parsing (`d01_arrays_strings`)
| Problem | Focus / GCA Slot | Problem File | Adjacent Solution |
|---|---|---|---|
| **Neighbor Peaks** | Q1 Array neighbor bounds | [NeighborPeaksProblem.kt](src/main/kotlin/gca/d01_arrays_strings/p01_neighbor_peaks/NeighborPeaksProblem.kt) | [NeighborPeaksSolution.kt](src/main/kotlin/gca/d01_arrays_strings/p01_neighbor_peaks/NeighborPeaksSolution.kt) |
| **Sawtooth Subarrays** | Q2/Q4 Alternating diff streaks (`Long`) | [SawtoothSubarraysProblem.kt](src/main/kotlin/gca/d01_arrays_strings/p02_sawtooth_subarrays/SawtoothSubarraysProblem.kt) | [SawtoothSubarraysSolution.kt](src/main/kotlin/gca/d01_arrays_strings/p02_sawtooth_subarrays/SawtoothSubarraysSolution.kt) |
| **Snake to Camel** | Q1/Q2 Token & underscore preservation | [SnakeToCamelProblem.kt](src/main/kotlin/gca/d01_arrays_strings/p03_snake_to_camel/SnakeToCamelProblem.kt) | [SnakeToCamelSolution.kt](src/main/kotlin/gca/d01_arrays_strings/p03_snake_to_camel/SnakeToCamelSolution.kt) |

### Domain 2 — 2D Matrix & Stateful Simulation (`d02_matrix_simulation`)
| Problem | Focus / GCA Slot | Problem File | Adjacent Solution |
|---|---|---|---|
| **Spiral Boundary** | Q3 4-boundary / direction-vector traversal | [SpiralBoundaryProblem.kt](src/main/kotlin/gca/d02_matrix_simulation/p01_spiral_boundary/SpiralBoundaryProblem.kt) | [SpiralBoundarySolution.kt](src/main/kotlin/gca/d02_matrix_simulation/p01_spiral_boundary/SpiralBoundarySolution.kt) |
| **Gravity Collapse** | Q3 Column gravity drop with obstacles | [GravityCollapseProblem.kt](src/main/kotlin/gca/d02_matrix_simulation/p02_gravity_collapse/GravityCollapseProblem.kt) | [GravityCollapseSolution.kt](src/main/kotlin/gca/d02_matrix_simulation/p02_gravity_collapse/GravityCollapseSolution.kt) |
| **Diagonal Zigzag** | Q3 Anti-diagonal (`r + c`) alternating walk | [DiagonalZigzagProblem.kt](src/main/kotlin/gca/d02_matrix_simulation/p03_diagonal_zigzag/DiagonalZigzagProblem.kt) | [DiagonalZigzagSolution.kt](src/main/kotlin/gca/d02_matrix_simulation/p03_diagonal_zigzag/DiagonalZigzagSolution.kt) |

### Domain 3 — HashMaps, Pair Counting & Prefix Sums (`d03_hashmaps_pairs`)
| Problem | Focus / GCA Slot | Problem File | Adjacent Solution |
|---|---|---|---|
| **Modulo Pairs** | Q4 Complement remainder pairs (`Long`, negatives) | [ModuloPairsProblem.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p01_modulo_pairs/ModuloPairsProblem.kt) | [ModuloPairsSolution.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p01_modulo_pairs/ModuloPairsSolution.kt) |
| **Digit Anagram Pairs** | Q4 Canonical digit signatures + pairs | [DigitAnagramPairsProblem.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p02_digit_anagram_pairs/DigitAnagramPairsProblem.kt) | [DigitAnagramPairsSolution.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p02_digit_anagram_pairs/DigitAnagramPairsSolution.kt) |
| **Subarray Sum Target** | Q4 Prefix sum + frequency map (with negatives) | [SubarraySumTargetProblem.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p03_subarray_sum_target/SubarraySumTargetProblem.kt) | [SubarraySumTargetSolution.kt](src/main/kotlin/gca/d03_hashmaps_pairs/p03_subarray_sum_target/SubarraySumTargetSolution.kt) |

### Domain 4 — Sliding Windows & Intervals (`d04_sliding_window_intervals`)
| Problem | Focus / GCA Slot | Problem File | Adjacent Solution |
|---|---|---|---|
| **Longest Unique Window** | Q2/Q4 Variable window / last-seen index | [LongestUniqueWindowProblem.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p01_longest_unique_window/LongestUniqueWindowProblem.kt) | [LongestUniqueWindowSolution.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p01_longest_unique_window/LongestUniqueWindowSolution.kt) |
| **Merge Time Windows** | Q2/Q4 Interval sorting & linear sweep | [MergeTimeWindowsProblem.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p02_merge_time_windows/MergeTimeWindowsProblem.kt) | [MergeTimeWindowsSolution.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p02_merge_time_windows/MergeTimeWindowsSolution.kt) |
| **Max K Distinct Window** | Q4 Bounded distinct-count sliding window | [MaxKDistinctWindowProblem.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p03_max_k_distinct_window/MaxKDistinctWindowProblem.kt) | [MaxKDistinctWindowSolution.kt](src/main/kotlin/gca/d04_sliding_window_intervals/p03_max_k_distinct_window/MaxKDistinctWindowSolution.kt) |

### Domain 5 — Binary Search on Answer, Grid BFS & Heaps (`d05_binary_search_bfs`)
| Problem | Focus / GCA Slot | Problem File | Adjacent Solution |
|---|---|---|---|
| **Ribbon Cutting** | Q4 Monotonic feasibility binary search (`Long`) | [RibbonCuttingProblem.kt](src/main/kotlin/gca/d05_binary_search_bfs/p01_ribbon_cutting/RibbonCuttingProblem.kt) | [RibbonCuttingSolution.kt](src/main/kotlin/gca/d05_binary_search_bfs/p01_ribbon_cutting/RibbonCuttingSolution.kt) |
| **Grid Spread BFS** | Q4 Multi-source level-order BFS (`ArrayDeque`) | [GridSpreadBfsProblem.kt](src/main/kotlin/gca/d05_binary_search_bfs/p02_grid_spread_bfs/GridSpreadBfsProblem.kt) | [GridSpreadBfsSolution.kt](src/main/kotlin/gca/d05_binary_search_bfs/p02_grid_spread_bfs/GridSpreadBfsSolution.kt) |
| **Kth Largest Stream** | Q2/Q4 Min-heap streaming top-k (`PriorityQueue`) | [KthLargestStreamProblem.kt](src/main/kotlin/gca/d05_binary_search_bfs/p03_kth_largest_stream/KthLargestStreamProblem.kt) | [KthLargestStreamSolution.kt](src/main/kotlin/gca/d05_binary_search_bfs/p03_kth_largest_stream/KthLargestStreamSolution.kt) |
