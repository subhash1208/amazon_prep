# 🚀 Amazon SDE-1 / AUTA — Complete Coding Interview Preparation Guide

> **Target Roles:** SDE-1 (Software Development Engineer 1) & AUTA (Amazon University Technical Academy)
> **Interview Format:** Online Assessment → 3 Onsite Rounds (DSA Coding + Leadership Principles + Bar Raiser)
> **Difficulty Range:** Easy to Medium-Hard (LeetCode scale)
> **Last Updated:** February 2026

---

## 📋 Interview Round Breakdown

| Round | Focus | Duration |
|-------|-------|----------|
| **Round 1 — DSA Coding** | 2 coding problems + LP questions | ~60 min |
| **Round 2 — DSA Coding + LP Deep Dive** | 1-2 coding problems + behavioral | ~60 min |
| **Round 3 — Bar Raiser** | Behavioral (LP heavy) + 1 coding/design problem | ~60 min |

> **Key Insight:** Amazon expects optimized solutions with clean code, proper edge case handling, and clear time/space complexity analysis. Communicate your thought process throughout.

---

## 📖 Study Order (Systematic Progression)

Study these categories in the order listed. Each builds on concepts from the previous one.

```
1. Arrays & Hashing          → Foundation of everything
2. Two Pointers              → Builds on array traversal
3. Sliding Window            → Extension of two pointers
4. Binary Search             → Searching in sorted structures
5. Strings                   → Pattern matching, manipulation
6. Stacks & Queues           → LIFO/FIFO patterns, monotonic stacks
7. Linked Lists              → Pointer manipulation
8. Trees & BST               → Recursive thinking, DFS/BFS on trees
9. Heaps / Priority Queues   → Top-K patterns, scheduling
10. Graphs (BFS/DFS)         → Multi-source BFS, topological sort
11. Dynamic Programming      → Optimization, memoization
12. Backtracking & Recursion → Exhaustive search, pruning
13. Greedy                   → Local optimal → global optimal
14. Design (OOD/LLD)         → Data structure design questions
```

---

## 1️⃣ Arrays & Hashing

**Prerequisites:** Basic array operations, hash map/set usage, time complexity analysis (Big O), iteration patterns

**Why first:** Nearly every interview starts here. Arrays are the most fundamental data structure and hashing is the #1 optimization trick.

### 🔴 Tier A — Must Do (Leave Nothing)

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Two Sum | Easy | [LC 1](https://leetcode.com/problems/two-sum/) | [TUF](https://takeuforward.org/data-structure/two-sum-check-if-a-pair-with-given-sum-exists-in-array/) |
| 2 | Best Time to Buy and Sell Stock | Easy | [LC 121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [TUF](https://takeuforward.org/data-structure/stock-buy-and-sell/) |
| 3 | Maximum Subarray (Kadane's) | Medium | [LC 53](https://leetcode.com/problems/maximum-subarray/) | [TUF](https://takeuforward.org/data-structure/kadanes-algorithm-maximum-subarray-sum-in-an-array/) |
| 4 | Product of Array Except Self | Medium | [LC 238](https://leetcode.com/problems/product-of-array-except-self/) | [TUF](https://takeuforward.org/array/product-of-array-except-self/) |
| 5 | Contains Duplicate | Easy | [LC 217](https://leetcode.com/problems/contains-duplicate/) | [NeetCode](https://neetcode.io/problems/duplicate-integer) |
| 6 | Subarray Sum Equals K | Medium | [LC 560](https://leetcode.com/problems/subarray-sum-equals-k/) | [TUF](https://takeuforward.org/arrays/count-subarray-sum-equals-k/) |
| 7 | Merge Intervals | Medium | [LC 56](https://leetcode.com/problems/merge-intervals/) | [TUF](https://takeuforward.org/data-structure/merge-overlapping-sub-intervals/) |
| 8 | Insert Interval | Medium | [LC 57](https://leetcode.com/problems/insert-interval/) | [NeetCode](https://neetcode.io/problems/insert-new-interval) |
| 9 | Sort Colors (Dutch National Flag) | Medium | [LC 75](https://leetcode.com/problems/sort-colors/) | [TUF](https://takeuforward.org/data-structure/sort-an-array-of-0s-1s-and-2s/) |
| 10 | Move Zeroes | Easy | [LC 283](https://leetcode.com/problems/move-zeroes/) | [NeetCode](https://neetcode.io/problems/move-zeroes) |
| 11 | Missing Number | Easy | [LC 268](https://leetcode.com/problems/missing-number/) | [TUF](https://takeuforward.org/arrays/find-the-missing-number-in-an-array/) |
| 12 | Majority Element | Easy | [LC 169](https://leetcode.com/problems/majority-element/) | [TUF](https://takeuforward.org/data-structure/find-the-majority-element-that-occurs-more-than-n-2-times/) |
| 13 | Set Matrix Zeroes | Medium | [LC 73](https://leetcode.com/problems/set-matrix-zeroes/) | [TUF](https://takeuforward.org/data-structure/set-matrix-zero/) |
| 14 | Spiral Matrix | Medium | [LC 54](https://leetcode.com/problems/spiral-matrix/) | [TUF](https://takeuforward.org/data-structure/spiral-traversal-of-matrix/) |
| 15 | Next Permutation | Medium | [LC 31](https://leetcode.com/problems/next-permutation/) | [TUF](https://takeuforward.org/data-structure/next_permutation-find-next-lexicographically-greater-permutation/) |

### 🟡 Tier B — Strong Add-On (Increases Your Chances)

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 16 | Maximum Product Subarray | Medium | [LC 152](https://leetcode.com/problems/maximum-product-subarray/) | [TUF](https://takeuforward.org/data-structure/maximum-product-subarray-in-an-array/) |
| 17 | Container With Most Water | Medium | [LC 11](https://leetcode.com/problems/container-with-most-water/) | [NeetCode](https://neetcode.io/problems/max-water-container) |
| 18 | 3Sum | Medium | [LC 15](https://leetcode.com/problems/3sum/) | [TUF](https://takeuforward.org/data-structure/3-sum-find-all-triplets-that-add-up-to-a-given-sum/) |
| 19 | 3Sum Closest | Medium | [LC 16](https://leetcode.com/problems/3sum-closest/) | [NeetCode](https://neetcode.io/problems/three-sum) |
| 20 | Longest Consecutive Sequence | Medium | [LC 128](https://leetcode.com/problems/longest-consecutive-sequence/) | [TUF](https://takeuforward.org/data-structure/longest-consecutive-sequence-in-an-array/) |
| 21 | Rotate Array | Medium | [LC 189](https://leetcode.com/problems/rotate-array/) | [NeetCode](https://neetcode.io/problems/rotate-array) |
| 22 | Majority Element II | Medium | [LC 229](https://leetcode.com/problems/majority-element-ii/) | [TUF](https://takeuforward.org/data-structure/majority-elementsn-3-times-find-the-elements-that-appears-more-than-n-3-times-in-the-array/) |
| 23 | Increasing Triplet Subsequence | Medium | [LC 334](https://leetcode.com/problems/increasing-triplet-subsequence/) | [NeetCode](https://neetcode.io/problems/increasing-triplet-subsequence) |
| 24 | Maximum Points from Cards | Medium | [LC 1423](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) | [NeetCode](https://neetcode.io/problems/maximum-points-you-can-obtain-from-cards) |
| 25 | Diagonal Traverse | Medium | [LC 498](https://leetcode.com/problems/diagonal-traverse/) | [LeetCode Discuss](https://leetcode.com/problems/diagonal-traverse/solutions/) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 26 | First Missing Positive | Hard | [LC 41](https://leetcode.com/problems/first-missing-positive/) | [TUF](https://takeuforward.org/data-structure/first-missing-positive/) |
| 27 | Trapping Rain Water | Hard | [LC 42](https://leetcode.com/problems/trapping-rain-water/) | [TUF](https://takeuforward.org/data-structure/trapping-rainwater/) |
| 28 | Longest Mountain in Array | Medium | [LC 845](https://leetcode.com/problems/longest-mountain-in-array/) | [LeetCode Discuss](https://leetcode.com/problems/longest-mountain-in-array/solutions/) |
| 29 | Maximum Sum Circular Subarray | Medium | [LC 918](https://leetcode.com/problems/maximum-sum-circular-subarray/) | [NeetCode](https://neetcode.io/problems/maximum-sum-circular-subarray) |
| 30 | Count Square Submatrices with All Ones | Medium | [LC 1277](https://leetcode.com/problems/count-square-submatrices-with-all-ones/) | [LeetCode Discuss](https://leetcode.com/problems/count-square-submatrices-with-all-ones/solutions/) |

---

## 2️⃣ Two Pointers

**Prerequisites:** Array traversal, sorting algorithms, understanding of pointer movement strategies

**Why next:** Two pointers is the most common optimization pattern for array/string problems. Builds directly on array fundamentals.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Valid Palindrome | Easy | [LC 125](https://leetcode.com/problems/valid-palindrome/) | [NeetCode](https://neetcode.io/problems/is-palindrome) |
| 2 | Two Sum II (Sorted Array) | Medium | [LC 167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | [NeetCode](https://neetcode.io/problems/two-integer-sum-ii) |
| 3 | 3Sum | Medium | [LC 15](https://leetcode.com/problems/3sum/) | [TUF](https://takeuforward.org/data-structure/3-sum-find-all-triplets-that-add-up-to-a-given-sum/) |
| 4 | Container With Most Water | Medium | [LC 11](https://leetcode.com/problems/container-with-most-water/) | [NeetCode](https://neetcode.io/problems/max-water-container) |
| 5 | Remove Duplicates from Sorted Array | Easy | [LC 26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | [TUF](https://takeuforward.org/data-structure/remove-duplicates-in-place-from-sorted-array/) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 6 | Trapping Rain Water | Hard | [LC 42](https://leetcode.com/problems/trapping-rain-water/) | [TUF](https://takeuforward.org/data-structure/trapping-rainwater/) |
| 7 | Sort Colors | Medium | [LC 75](https://leetcode.com/problems/sort-colors/) | [TUF](https://takeuforward.org/data-structure/sort-an-array-of-0s-1s-and-2s/) |
| 8 | Boats to Save People | Medium | [LC 881](https://leetcode.com/problems/boats-to-save-people/) | [NeetCode](https://neetcode.io/problems/boats-to-save-people) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 9 | 4Sum | Medium | [LC 18](https://leetcode.com/problems/4sum/) | [TUF](https://takeuforward.org/data-structure/4-sum-find-quads-that-add-up-to-a-target-value/) |
| 10 | Minimum Size Subarray Sum | Medium | [LC 209](https://leetcode.com/problems/minimum-size-subarray-sum/) | [NeetCode](https://neetcode.io/problems/minimum-size-subarray-sum) |

---

## 3️⃣ Sliding Window

**Prerequisites:** Two pointers, hash maps, understanding of window expansion/contraction

**Why next:** Direct extension of two pointers. Amazon loves sliding window problems — they appear frequently in OAs and onsite rounds.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Longest Substring Without Repeating Characters | Medium | [LC 3](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | [TUF](https://takeuforward.org/data-structure/length-of-longest-substring-without-any-repeating-character/) |
| 2 | Minimum Window Substring | Hard | [LC 76](https://leetcode.com/problems/minimum-window-substring/) | [TUF](https://takeuforward.org/data-structure/minimum-window-substring/) |
| 3 | Permutation in String | Medium | [LC 567](https://leetcode.com/problems/permutation-in-string/) | [NeetCode](https://neetcode.io/problems/permutation-string) |
| 4 | Find All Anagrams in a String | Medium | [LC 438](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | [NeetCode](https://neetcode.io/problems/find-all-anagrams-in-a-string) |
| 5 | Sliding Window Maximum | Hard | [LC 239](https://leetcode.com/problems/sliding-window-maximum/) | [TUF](https://takeuforward.org/data-structure/sliding-window-maximum/) |
| 6 | Minimum Size Subarray Sum | Medium | [LC 209](https://leetcode.com/problems/minimum-size-subarray-sum/) | [NeetCode](https://neetcode.io/problems/minimum-size-subarray-sum) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 7 | Longest Repeating Character Replacement | Medium | [LC 424](https://leetcode.com/problems/longest-repeating-character-replacement/) | [NeetCode](https://neetcode.io/problems/longest-repeating-substring-with-replacement) |
| 8 | Maximum Points from Cards | Medium | [LC 1423](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) | [NeetCode](https://neetcode.io/problems/maximum-points-you-can-obtain-from-cards) |
| 9 | Fruit Into Baskets | Medium | [LC 904](https://leetcode.com/problems/fruit-into-baskets/) | [NeetCode](https://neetcode.io/problems/fruit-into-baskets) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 10 | Substring with Concatenation of All Words | Hard | [LC 30](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) | [LeetCode Discuss](https://leetcode.com/problems/substring-with-concatenation-of-all-words/solutions/) |
| 11 | Minimum Number of Flips to Make Binary String Alternating | Medium | [LC 1888](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/) | [NeetCode](https://neetcode.io/problems/minimum-number-of-flips-to-make-the-binary-string-alternating) |

---

## 4️⃣ Binary Search

**Prerequisites:** Sorted arrays, understanding of search space reduction, monotonic functions

**Why next:** Binary search is a core technique that Amazon tests frequently. It builds on array knowledge and is needed for many tree/graph problems later.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Binary Search | Easy | [LC 704](https://leetcode.com/problems/binary-search/) | [TUF](https://takeuforward.org/data-structure/binary-search-explained/) |
| 2 | Search in Rotated Sorted Array | Medium | [LC 33](https://leetcode.com/problems/search-in-rotated-sorted-array/) | [TUF](https://takeuforward.org/data-structure/search-element-in-a-rotated-sorted-array/) |
| 3 | Find Minimum in Rotated Sorted Array | Medium | [LC 153](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | [TUF](https://takeuforward.org/data-structure/minimum-in-rotated-sorted-array/) |
| 4 | Search a 2D Matrix | Medium | [LC 74](https://leetcode.com/problems/search-a-2d-matrix/) | [TUF](https://takeuforward.org/data-structure/search-in-a-sorted-2d-matrix/) |
| 5 | Koko Eating Bananas | Medium | [LC 875](https://leetcode.com/problems/koko-eating-bananas/) | [NeetCode](https://neetcode.io/problems/eating-bananas) |
| 6 | Find First and Last Position | Medium | [LC 34](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | [TUF](https://takeuforward.org/data-structure/last-occurrence-in-a-sorted-array/) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 7 | Median of Two Sorted Arrays | Hard | [LC 4](https://leetcode.com/problems/median-of-two-sorted-arrays/) | [TUF](https://takeuforward.org/data-structure/median-of-two-sorted-arrays-of-different-sizes/) |
| 8 | Time Based Key-Value Store | Medium | [LC 981](https://leetcode.com/problems/time-based-key-value-store/) | [NeetCode](https://neetcode.io/problems/time-based-key-value-store) |
| 9 | Search in Rotated Sorted Array II | Medium | [LC 81](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) | [TUF](https://takeuforward.org/data-structure/search-element-in-rotated-sorted-array-ii/) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 10 | Split Array Largest Sum | Hard | [LC 410](https://leetcode.com/problems/split-array-largest-sum/) | [NeetCode](https://neetcode.io/problems/split-array-largest-sum) |
| 11 | Capacity to Ship Packages | Medium | [LC 1011](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | [TUF](https://takeuforward.org/arrays/capacity-to-ship-packages-within-d-days/) |

---

## 5️⃣ Strings

**Prerequisites:** ASCII/character encoding, hash maps for frequency counting, two pointers on strings

**Why next:** String problems combine array techniques with pattern matching. Very common in Amazon interviews.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Valid Anagram | Easy | [LC 242](https://leetcode.com/problems/valid-anagram/) | [NeetCode](https://neetcode.io/problems/is-anagram) |
| 2 | Group Anagrams | Medium | [LC 49](https://leetcode.com/problems/group-anagrams/) | [NeetCode](https://neetcode.io/problems/anagram-groups) |
| 3 | Longest Palindromic Substring | Medium | [LC 5](https://leetcode.com/problems/longest-palindromic-substring/) | [TUF](https://takeuforward.org/data-structure/longest-palindromic-substring/) |
| 4 | String to Integer (atoi) | Medium | [LC 8](https://leetcode.com/problems/string-to-integer-atoi/) | [LeetCode Discuss](https://leetcode.com/problems/string-to-integer-atoi/solutions/) |
| 5 | Valid Parentheses | Easy | [LC 20](https://leetcode.com/problems/valid-parentheses/) | [TUF](https://takeuforward.org/data-structure/check-for-balanced-parentheses/) |
| 6 | Longest Common Prefix | Easy | [LC 14](https://leetcode.com/problems/longest-common-prefix/) | [NeetCode](https://neetcode.io/problems/longest-common-prefix) |
| 7 | Reverse Words in a String | Medium | [LC 151](https://leetcode.com/problems/reverse-words-in-a-string/) | [LeetCode Discuss](https://leetcode.com/problems/reverse-words-in-a-string/solutions/) |
| 8 | Palindromic Substrings | Medium | [LC 647](https://leetcode.com/problems/palindromic-substrings/) | [NeetCode](https://neetcode.io/problems/palindromic-substrings) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 9 | Reorganize String | Medium | [LC 767](https://leetcode.com/problems/reorganize-string/) | [NeetCode](https://neetcode.io/problems/reorganize-string) |
| 10 | Encode and Decode Strings | Medium | [LC 271](https://leetcode.com/problems/encode-and-decode-strings/) | [NeetCode](https://neetcode.io/problems/encode-and-decode-strings) |
| 11 | Compare Version Numbers | Medium | [LC 165](https://leetcode.com/problems/compare-version-numbers/) | [LeetCode Discuss](https://leetcode.com/problems/compare-version-numbers/solutions/) |
| 12 | Isomorphic Strings | Easy | [LC 205](https://leetcode.com/problems/isomorphic-strings/) | [NeetCode](https://neetcode.io/problems/isomorphic-strings) |
| 13 | Word Pattern | Easy | [LC 290](https://leetcode.com/problems/word-pattern/) | [LeetCode Discuss](https://leetcode.com/problems/word-pattern/solutions/) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 14 | Integer to Roman | Medium | [LC 12](https://leetcode.com/problems/integer-to-roman/) | [NeetCode](https://neetcode.io/problems/integer-to-roman) |
| 15 | Roman to Integer | Easy | [LC 13](https://leetcode.com/problems/roman-to-integer/) | [NeetCode](https://neetcode.io/problems/roman-to-integer) |
| 16 | Count and Say | Medium | [LC 38](https://leetcode.com/problems/count-and-say/) | [LeetCode Discuss](https://leetcode.com/problems/count-and-say/solutions/) |

---

## 6️⃣ Stacks & Queues

**Prerequisites:** LIFO/FIFO concepts, linked list basics, understanding of monotonic patterns

**Why next:** Stacks power expression evaluation, parentheses matching, and monotonic patterns. Amazon asks stack problems in ~15% of DSA rounds.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Valid Parentheses | Easy | [LC 20](https://leetcode.com/problems/valid-parentheses/) | [TUF](https://takeuforward.org/data-structure/check-for-balanced-parentheses/) |
| 2 | Min Stack | Medium | [LC 155](https://leetcode.com/problems/min-stack/) | [TUF](https://takeuforward.org/data-structure/implement-min-stack-o2n-and-on-space-complexity/) |
| 3 | Daily Temperatures | Medium | [LC 739](https://leetcode.com/problems/daily-temperatures/) | [NeetCode](https://neetcode.io/problems/daily-temperatures) |
| 4 | Evaluate Reverse Polish Notation | Medium | [LC 150](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | [NeetCode](https://neetcode.io/problems/evaluate-reverse-polish-notation) |
| 5 | Next Greater Element I | Easy | [LC 496](https://leetcode.com/problems/next-greater-element-i/) | [TUF](https://takeuforward.org/data-structure/next-greater-element-using-stack/) |
| 6 | Implement Queue using Stacks | Easy | [LC 232](https://leetcode.com/problems/implement-queue-using-stacks/) | [NeetCode](https://neetcode.io/problems/implement-queue-using-stacks) |
| 7 | Decode String | Medium | [LC 394](https://leetcode.com/problems/decode-string/) | [NeetCode](https://neetcode.io/problems/decode-string) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 8 | Largest Rectangle in Histogram | Hard | [LC 84](https://leetcode.com/problems/largest-rectangle-in-histogram/) | [TUF](https://takeuforward.org/data-structure/area-of-largest-rectangle-in-histogram/) |
| 9 | Basic Calculator II | Medium | [LC 227](https://leetcode.com/problems/basic-calculator-ii/) | [NeetCode](https://neetcode.io/problems/basic-calculator-ii) |
| 10 | Next Greater Element II | Medium | [LC 503](https://leetcode.com/problems/next-greater-element-ii/) | [TUF](https://takeuforward.org/data-structure/next-greater-element-ii/) |
| 11 | Online Stock Span | Medium | [LC 901](https://leetcode.com/problems/online-stock-span/) | [NeetCode](https://neetcode.io/problems/online-stock-span) |
| 12 | Asteroid Collision | Medium | [LC 735](https://leetcode.com/problems/asteroid-collision/) | [NeetCode](https://neetcode.io/problems/asteroid-collision) |
| 13 | Remove K Digits | Medium | [LC 402](https://leetcode.com/problems/remove-k-digits/) | [NeetCode](https://neetcode.io/problems/remove-k-digits) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 14 | Basic Calculator | Hard | [LC 224](https://leetcode.com/problems/basic-calculator/) | [NeetCode](https://neetcode.io/problems/basic-calculator) |
| 15 | Maximum Frequency Stack | Hard | [LC 895](https://leetcode.com/problems/maximum-frequency-stack/) | [NeetCode](https://neetcode.io/problems/maximum-frequency-stack) |
| 16 | Sum of Subarray Minimums | Medium | [LC 907](https://leetcode.com/problems/sum-of-subarray-minimums/) | [NeetCode](https://neetcode.io/problems/sum-of-subarray-minimums) |
| 17 | Car Fleet | Medium | [LC 853](https://leetcode.com/problems/car-fleet/) | [NeetCode](https://neetcode.io/problems/car-fleet) |
| 18 | Design Browser History | Medium | [LC 1472](https://leetcode.com/problems/design-browser-history/) | [LeetCode Discuss](https://leetcode.com/problems/design-browser-history/solutions/) |

---

## 7️⃣ Linked Lists

**Prerequisites:** Pointer/reference concepts, node-based data structures, recursion basics

**Why next:** Linked list problems test pointer manipulation skills. They're a staple in Amazon interviews and build intuition for trees.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Reverse Linked List | Easy | [LC 206](https://leetcode.com/problems/reverse-linked-list/) | [TUF](https://takeuforward.org/data-structure/reverse-a-linked-list/) |
| 2 | Merge Two Sorted Lists | Easy | [LC 21](https://leetcode.com/problems/merge-two-sorted-lists/) | [TUF](https://takeuforward.org/data-structure/merge-two-sorted-linked-lists/) |
| 3 | Linked List Cycle | Easy | [LC 141](https://leetcode.com/problems/linked-list-cycle/) | [TUF](https://takeuforward.org/data-structure/detect-a-cycle-in-a-linked-list/) |
| 4 | Linked List Cycle II | Medium | [LC 142](https://leetcode.com/problems/linked-list-cycle-ii/) | [TUF](https://takeuforward.org/data-structure/starting-point-of-loop-in-a-linked-list/) |
| 5 | Remove Nth Node From End | Medium | [LC 19](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | [TUF](https://takeuforward.org/data-structure/remove-n-th-node-from-the-end-of-a-linked-list/) |
| 6 | Add Two Numbers | Medium | [LC 2](https://leetcode.com/problems/add-two-numbers/) | [TUF](https://takeuforward.org/data-structure/add-two-numbers-represented-as-linked-lists/) |
| 7 | Copy List with Random Pointer | Medium | [LC 138](https://leetcode.com/problems/copy-list-with-random-pointer/) | [TUF](https://takeuforward.org/data-structure/clone-linked-list-with-random-and-next-pointer/) |
| 8 | Reorder List | Medium | [LC 143](https://leetcode.com/problems/reorder-list/) | [NeetCode](https://neetcode.io/problems/reorder-linked-list) |
| 9 | Palindrome Linked List | Easy | [LC 234](https://leetcode.com/problems/palindrome-linked-list/) | [TUF](https://takeuforward.org/data-structure/check-if-given-linked-list-is-plaindrome/) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 10 | Merge K Sorted Lists | Hard | [LC 23](https://leetcode.com/problems/merge-k-sorted-lists/) | [TUF](https://takeuforward.org/data-structure/merge-k-sorted-linked-lists/) |
| 11 | Reverse Linked List II | Medium | [LC 92](https://leetcode.com/problems/reverse-linked-list-ii/) | [NeetCode](https://neetcode.io/problems/reverse-linked-list-ii) |
| 12 | Sort List | Medium | [LC 148](https://leetcode.com/problems/sort-list/) | [TUF](https://takeuforward.org/data-structure/sort-linked-list/) |
| 13 | Intersection of Two Linked Lists | Easy | [LC 160](https://leetcode.com/problems/intersection-of-two-linked-lists/) | [TUF](https://takeuforward.org/data-structure/find-intersection-of-two-linked-lists/) |
| 14 | Odd Even Linked List | Medium | [LC 328](https://leetcode.com/problems/odd-even-linked-list/) | [NeetCode](https://neetcode.io/problems/odd-even-linked-list) |
| 15 | Swap Nodes in Pairs | Medium | [LC 24](https://leetcode.com/problems/swap-nodes-in-pairs/) | [NeetCode](https://neetcode.io/problems/swap-nodes-in-pairs) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 16 | Reverse Nodes in K-Group | Hard | [LC 25](https://leetcode.com/problems/reverse-nodes-in-k-group/) | [TUF](https://takeuforward.org/data-structure/reverse-linked-list-in-groups-of-size-k/) |
| 17 | Flatten a Multilevel Doubly Linked List | Medium | [LC 430](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/) | [LeetCode Discuss](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/solutions/) |
| 18 | Design Linked List | Medium | [LC 707](https://leetcode.com/problems/design-linked-list/) | [NeetCode](https://neetcode.io/problems/design-linked-list) |

---

## 8️⃣ Trees & Binary Search Trees

**Prerequisites:** Recursion, DFS/BFS concepts, stack/queue for iterative traversals, binary search for BST operations

**Why next:** Trees are the single most tested topic at Amazon SDE-1 interviews. Expect at least 1 tree problem in your onsite.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Maximum Depth of Binary Tree | Easy | [LC 104](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | [TUF](https://takeuforward.org/data-structure/maximum-depth-of-a-binary-tree/) |
| 2 | Invert Binary Tree | Easy | [LC 226](https://leetcode.com/problems/invert-binary-tree/) | [TUF](https://takeuforward.org/data-structure/invert-a-binary-tree/) |
| 3 | Binary Tree Level Order Traversal | Medium | [LC 102](https://leetcode.com/problems/binary-tree-level-order-traversal/) | [TUF](https://takeuforward.org/data-structure/level-order-traversal-of-a-binary-tree/) |
| 4 | Validate Binary Search Tree | Medium | [LC 98](https://leetcode.com/problems/validate-binary-search-tree/) | [TUF](https://takeuforward.org/data-structure/check-if-a-tree-is-a-bst-or-bst-or-not/) |
| 5 | Lowest Common Ancestor of Binary Tree | Medium | [LC 236](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | [TUF](https://takeuforward.org/data-structure/lowest-common-ancestor-for-two-given-nodes/) |
| 6 | Binary Tree Zigzag Level Order | Medium | [LC 103](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | [TUF](https://takeuforward.org/data-structure/zig-zag-traversal-of-binary-tree/) |
| 7 | Symmetric Tree | Easy | [LC 101](https://leetcode.com/problems/symmetric-tree/) | [TUF](https://takeuforward.org/data-structure/check-for-symmetrical-binary-tree/) |
| 8 | Diameter of Binary Tree | Easy | [LC 543](https://leetcode.com/problems/diameter-of-binary-tree/) | [TUF](https://takeuforward.org/data-structure/calculate-the-diameter-of-a-binary-tree/) |
| 9 | Binary Tree Maximum Path Sum | Hard | [LC 124](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | [TUF](https://takeuforward.org/data-structure/maximum-sum-path-in-binary-tree/) |
| 10 | Serialize and Deserialize Binary Tree | Hard | [LC 297](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | [TUF](https://takeuforward.org/data-structure/serialize-and-deserialize-binary-tree/) |
| 11 | Kth Smallest Element in BST | Medium | [LC 230](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | [TUF](https://takeuforward.org/data-structure/kth-smallest-largest-element-in-binary-search-tree/) |
| 12 | Convert Sorted Array to BST | Easy | [LC 108](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | [NeetCode](https://neetcode.io/problems/convert-sorted-array-to-binary-search-tree) |
| 13 | Binary Tree Right Side View | Medium | [LC 199](https://leetcode.com/problems/binary-tree-right-side-view/) | [TUF](https://takeuforward.org/data-structure/right-left-view-of-binary-tree/) |
| 14 | Path Sum | Easy | [LC 112](https://leetcode.com/problems/path-sum/) | [NeetCode](https://neetcode.io/problems/path-sum) |
| 15 | Path Sum II | Medium | [LC 113](https://leetcode.com/problems/path-sum-ii/) | [NeetCode](https://neetcode.io/problems/path-sum-ii) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 16 | Flatten Binary Tree to Linked List | Medium | [LC 114](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | [TUF](https://takeuforward.org/data-structure/flatten-binary-tree-to-linked-list/) |
| 17 | Construct Binary Tree from Preorder and Inorder | Medium | [LC 105](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | [TUF](https://takeuforward.org/data-structure/construct-a-binary-tree-from-inorder-and-preorder-traversal/) |
| 18 | Count Univalue Subtrees | Medium | [LC 250](https://leetcode.com/problems/count-univalue-subtrees/) | [LeetCode Discuss](https://leetcode.com/problems/count-univalue-subtrees/solutions/) |
| 19 | Vertical Order Traversal | Hard | [LC 987](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) | [TUF](https://takeuforward.org/data-structure/vertical-order-traversal-of-binary-tree/) |
| 20 | All Nodes Distance K in Binary Tree | Medium | [LC 863](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) | [TUF](https://takeuforward.org/binary-tree/print-all-the-nodes-at-a-distance-of-k-in-a-binary-tree/) |
| 21 | Balanced Binary Tree | Easy | [LC 110](https://leetcode.com/problems/balanced-binary-tree/) | [TUF](https://takeuforward.org/data-structure/check-if-the-binary-tree-is-balanced-binary-tree/) |
| 22 | BST Iterator | Medium | [LC 173](https://leetcode.com/problems/binary-search-tree-iterator/) | [TUF](https://takeuforward.org/data-structure/implement-binary-search-tree-iterator/) |
| 23 | Delete Node in a BST | Medium | [LC 450](https://leetcode.com/problems/delete-node-in-a-bst/) | [NeetCode](https://neetcode.io/problems/delete-node-in-a-bst) |
| 24 | Range Sum of BST | Easy | [LC 938](https://leetcode.com/problems/range-sum-of-bst/) | [NeetCode](https://neetcode.io/problems/range-sum-of-bst) |
| 25 | Count Good Nodes in Binary Tree | Medium | [LC 1448](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | [NeetCode](https://neetcode.io/problems/count-good-nodes-in-binary-tree) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 26 | House Robber III | Medium | [LC 337](https://leetcode.com/problems/house-robber-iii/) | [NeetCode](https://neetcode.io/problems/house-robber-iii) |
| 27 | Maximum Width of Binary Tree | Medium | [LC 662](https://leetcode.com/problems/maximum-width-of-binary-tree/) | [TUF](https://takeuforward.org/data-structure/maximum-width-of-a-binary-tree/) |
| 28 | Find Duplicate Subtrees | Medium | [LC 652](https://leetcode.com/problems/find-duplicate-subtrees/) | [NeetCode](https://neetcode.io/problems/find-duplicate-subtrees) |
| 29 | Binary Tree Cameras | Hard | [LC 968](https://leetcode.com/problems/binary-tree-cameras/) | [NeetCode](https://neetcode.io/problems/binary-tree-cameras) |
| 30 | Largest BST Subtree | Medium | [LC 333](https://leetcode.com/problems/largest-bst-subtree/) | [LeetCode Discuss](https://leetcode.com/problems/largest-bst-subtree/solutions/) |

---

## 9️⃣ Heaps / Priority Queues

**Prerequisites:** Binary heap concepts, comparator functions, understanding of top-K patterns

**Why next:** Heaps are essential for scheduling, top-K, and median problems — all Amazon favorites.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Kth Largest Element in Array | Medium | [LC 215](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [TUF](https://takeuforward.org/data-structure/kth-largest-smallest-element-in-an-array/) |
| 2 | Top K Frequent Elements | Medium | [LC 347](https://leetcode.com/problems/top-k-frequent-elements/) | [TUF](https://takeuforward.org/data-structure/top-k-frequent-elements/) |
| 3 | Find Median from Data Stream | Hard | [LC 295](https://leetcode.com/problems/find-median-from-data-stream/) | [TUF](https://takeuforward.org/data-structure/median-in-a-stream-of-integers/) |
| 4 | Merge K Sorted Lists | Hard | [LC 23](https://leetcode.com/problems/merge-k-sorted-lists/) | [TUF](https://takeuforward.org/data-structure/merge-k-sorted-linked-lists/) |
| 5 | K Closest Points to Origin | Medium | [LC 973](https://leetcode.com/problems/k-closest-points-to-origin/) | [NeetCode](https://neetcode.io/problems/k-closest-points-to-origin) |
| 6 | Task Scheduler | Medium | [LC 621](https://leetcode.com/problems/task-scheduler/) | [NeetCode](https://neetcode.io/problems/task-scheduling) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 7 | Top K Frequent Words | Medium | [LC 692](https://leetcode.com/problems/top-k-frequent-words/) | [NeetCode](https://neetcode.io/problems/top-k-frequent-words) |
| 8 | Reorganize String | Medium | [LC 767](https://leetcode.com/problems/reorganize-string/) | [NeetCode](https://neetcode.io/problems/reorganize-string) |
| 9 | Meeting Rooms II | Medium | [LC 253](https://leetcode.com/problems/meeting-rooms-ii/) | [NeetCode](https://neetcode.io/problems/meeting-rooms-ii) |
| 10 | Furthest Building You Can Reach | Medium | [LC 1642](https://leetcode.com/problems/furthest-building-you-can-reach/) | [NeetCode](https://neetcode.io/problems/furthest-building-you-can-reach) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 11 | IPO | Hard | [LC 502](https://leetcode.com/problems/ipo/) | [NeetCode](https://neetcode.io/problems/ipo) |
| 12 | Minimum Cost to Connect Sticks | Medium | [LC 1167](https://leetcode.com/problems/minimum-cost-to-connect-sticks/) | [LeetCode Discuss](https://leetcode.com/problems/minimum-cost-to-connect-sticks/solutions/) |
| 13 | Advantage Shuffle | Medium | [LC 870](https://leetcode.com/problems/advantage-shuffle/) | [LeetCode Discuss](https://leetcode.com/problems/advantage-shuffle/solutions/) |

---

## 🔟 Graphs (BFS / DFS / Union-Find)

**Prerequisites:** Adjacency list/matrix representation, BFS/DFS traversal, queue/stack, recursion, Union-Find basics

**Why next:** Graphs are the second most tested topic at Amazon after trees. BFS/DFS patterns from trees extend naturally here.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Number of Islands | Medium | [LC 200](https://leetcode.com/problems/number-of-islands/) | [TUF](https://takeuforward.org/data-structure/number-of-islands/) |
| 2 | Clone Graph | Medium | [LC 133](https://leetcode.com/problems/clone-graph/) | [NeetCode](https://neetcode.io/problems/clone-graph) |
| 3 | Course Schedule | Medium | [LC 207](https://leetcode.com/problems/course-schedule/) | [TUF](https://takeuforward.org/data-structure/course-schedule-i-and-ii-pre-requisite-tasks-topological-sort/) |
| 4 | Course Schedule II | Medium | [LC 210](https://leetcode.com/problems/course-schedule-ii/) | [TUF](https://takeuforward.org/data-structure/course-schedule-i-and-ii-pre-requisite-tasks-topological-sort/) |
| 5 | Rotting Oranges | Medium | [LC 994](https://leetcode.com/problems/rotting-oranges/) | [TUF](https://takeuforward.org/data-structure/rotten-oranges-bfs/) |
| 6 | Number of Provinces | Medium | [LC 547](https://leetcode.com/problems/number-of-provinces/) | [TUF](https://takeuforward.org/data-structure/number-of-provinces/) |
| 7 | Flood Fill | Easy | [LC 733](https://leetcode.com/problems/flood-fill/) | [TUF](https://takeuforward.org/graph/flood-fill-algorithm-graphs/) |
| 8 | Word Ladder | Hard | [LC 127](https://leetcode.com/problems/word-ladder/) | [TUF](https://takeuforward.org/graph/word-ladder-i-g-29/) |
| 9 | Max Area of Island | Medium | [LC 695](https://leetcode.com/problems/max-area-of-island/) | [NeetCode](https://neetcode.io/problems/max-area-of-island) |
| 10 | Graph Valid Tree | Medium | [LC 261](https://leetcode.com/problems/graph-valid-tree/) | [NeetCode](https://neetcode.io/problems/valid-tree) |
| 11 | Redundant Connection | Medium | [LC 684](https://leetcode.com/problems/redundant-connection/) | [NeetCode](https://neetcode.io/problems/redundant-connection) |
| 12 | Network Delay Time | Medium | [LC 743](https://leetcode.com/problems/network-delay-time/) | [NeetCode](https://neetcode.io/problems/network-delay-time) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 13 | Pacific Atlantic Water Flow | Medium | [LC 417](https://leetcode.com/problems/pacific-atlantic-water-flow/) | [NeetCode](https://neetcode.io/problems/pacific-atlantic-water-flow) |
| 14 | Accounts Merge | Medium | [LC 721](https://leetcode.com/problems/accounts-merge/) | [NeetCode](https://neetcode.io/problems/accounts-merge) |
| 15 | Cheapest Flights Within K Stops | Medium | [LC 787](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | [NeetCode](https://neetcode.io/problems/cheapest-flights-within-k-stops) |
| 16 | Alien Dictionary | Hard | [LC 269](https://leetcode.com/problems/alien-dictionary/) | [NeetCode](https://neetcode.io/problems/foreign-dictionary) |
| 17 | Is Graph Bipartite? | Medium | [LC 785](https://leetcode.com/problems/is-graph-bipartite/) | [NeetCode](https://neetcode.io/problems/is-graph-bipartite) |
| 18 | Shortest Path in Binary Matrix | Medium | [LC 1091](https://leetcode.com/problems/shortest-path-in-binary-matrix/) | [NeetCode](https://neetcode.io/problems/shortest-path-in-binary-matrix) |
| 19 | Evaluate Division | Medium | [LC 399](https://leetcode.com/problems/evaluate-division/) | [NeetCode](https://neetcode.io/problems/evaluate-division) |
| 20 | Open the Lock | Medium | [LC 752](https://leetcode.com/problems/open-the-lock/) | [NeetCode](https://neetcode.io/problems/open-the-lock) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 21 | Word Ladder II | Hard | [LC 126](https://leetcode.com/problems/word-ladder-ii/) | [TUF](https://takeuforward.org/graph/word-ladder-ii-g-30/) |
| 22 | Reconstruct Itinerary | Hard | [LC 332](https://leetcode.com/problems/reconstruct-itinerary/) | [NeetCode](https://neetcode.io/problems/reconstruct-itinerary) |
| 23 | Swim in Rising Water | Hard | [LC 778](https://leetcode.com/problems/swim-in-rising-water/) | [NeetCode](https://neetcode.io/problems/swim-in-rising-water) |
| 24 | Shortest Bridge | Medium | [LC 934](https://leetcode.com/problems/shortest-bridge/) | [NeetCode](https://neetcode.io/problems/shortest-bridge) |
| 25 | Count Sub Islands | Medium | [LC 1905](https://leetcode.com/problems/count-sub-islands/) | [NeetCode](https://neetcode.io/problems/count-sub-islands) |

---

## 1️⃣1️⃣ Dynamic Programming

**Prerequisites:** Recursion, memoization, tabulation, understanding of overlapping subproblems and optimal substructure

**Why next:** DP is the hardest category but appears in ~20% of Amazon SDE-1 rounds. Master the patterns, not individual problems.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Climbing Stairs | Easy | [LC 70](https://leetcode.com/problems/climbing-stairs/) | [TUF](https://takeuforward.org/data-structure/dynamic-programming-climbing-stairs/) |
| 2 | House Robber | Medium | [LC 198](https://leetcode.com/problems/house-robber/) | [TUF](https://takeuforward.org/data-structure/dynamic-programming-house-robber-dp-6/) |
| 3 | House Robber II | Medium | [LC 213](https://leetcode.com/problems/house-robber-ii/) | [TUF](https://takeuforward.org/data-structure/dynamic-programming-house-robber-2-dp-7/) |
| 4 | Coin Change | Medium | [LC 322](https://leetcode.com/problems/coin-change/) | [TUF](https://takeuforward.org/data-structure/minimum-coins-dp-20/) |
| 5 | Longest Increasing Subsequence | Medium | [LC 300](https://leetcode.com/problems/longest-increasing-subsequence/) | [TUF](https://takeuforward.org/data-structure/longest-increasing-subsequence-dp-41/) |
| 6 | Longest Common Subsequence | Medium | [LC 1143](https://leetcode.com/problems/longest-common-subsequence/) | [TUF](https://takeuforward.org/data-structure/longest-common-subsequence-dp-25/) |
| 7 | Word Break | Medium | [LC 139](https://leetcode.com/problems/word-break/) | [TUF](https://takeuforward.org/data-structure/word-break/) |
| 8 | Unique Paths | Medium | [LC 62](https://leetcode.com/problems/unique-paths/) | [TUF](https://takeuforward.org/data-structure/grid-unique-paths-dp-on-grids-dp8/) |
| 9 | Decode Ways | Medium | [LC 91](https://leetcode.com/problems/decode-ways/) | [NeetCode](https://neetcode.io/problems/decode-ways) |
| 10 | Partition Equal Subset Sum | Medium | [LC 416](https://leetcode.com/problems/partition-equal-subset-sum/) | [TUF](https://takeuforward.org/data-structure/partition-equal-subset-sum-dp-15/) |
| 11 | Edit Distance | Medium | [LC 72](https://leetcode.com/problems/edit-distance/) | [TUF](https://takeuforward.org/data-structure/edit-distance-dp-33/) |
| 12 | Min Cost Climbing Stairs | Easy | [LC 746](https://leetcode.com/problems/min-cost-climbing-stairs/) | [NeetCode](https://neetcode.io/problems/min-cost-climbing-stairs) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 13 | Coin Change II | Medium | [LC 518](https://leetcode.com/problems/coin-change-ii/) | [TUF](https://takeuforward.org/data-structure/coin-change-2-dp-22/) |
| 14 | Target Sum | Medium | [LC 494](https://leetcode.com/problems/target-sum/) | [TUF](https://takeuforward.org/data-structure/target-sum-dp-21/) |
| 15 | Best Time to Buy and Sell Stock with Cooldown | Medium | [LC 309](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | [TUF](https://takeuforward.org/data-structure/buy-and-sell-stocks-with-cooldown-dp-39/) |
| 16 | Longest Palindromic Subsequence | Medium | [LC 516](https://leetcode.com/problems/longest-palindromic-subsequence/) | [TUF](https://takeuforward.org/data-structure/longest-palindromic-subsequence-dp-28/) |
| 17 | Maximum Length of Repeated Subarray | Medium | [LC 718](https://leetcode.com/problems/maximum-length-of-repeated-subarray/) | [NeetCode](https://neetcode.io/problems/maximum-length-of-repeated-subarray) |
| 18 | Minimum Path Sum | Medium | [LC 64](https://leetcode.com/problems/minimum-path-sum/) | [TUF](https://takeuforward.org/data-structure/minimum-path-sum-in-a-grid-dp-10/) |
| 19 | Triangle | Medium | [LC 120](https://leetcode.com/problems/triangle/) | [TUF](https://takeuforward.org/data-structure/minimum-path-sum-in-triangular-grid-dp-11/) |
| 20 | Delete and Earn | Medium | [LC 740](https://leetcode.com/problems/delete-and-earn/) | [NeetCode](https://neetcode.io/problems/delete-and-earn) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 21 | Burst Balloons | Hard | [LC 312](https://leetcode.com/problems/burst-balloons/) | [TUF](https://takeuforward.org/data-structure/burst-balloons-partition-dp-dp-51/) |
| 22 | Word Break II | Hard | [LC 140](https://leetcode.com/problems/word-break-ii/) | [NeetCode](https://neetcode.io/problems/word-break-ii) |
| 23 | Best Time to Buy and Sell Stock III | Hard | [LC 123](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | [TUF](https://takeuforward.org/data-structure/buy-and-sell-stock-iii-dp-37/) |
| 24 | Best Time to Buy and Sell Stock IV | Hard | [LC 188](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/) | [TUF](https://takeuforward.org/data-structure/buy-and-sell-stock-iv-dp-38/) |
| 25 | Frog Jump | Hard | [LC 403](https://leetcode.com/problems/frog-jump/) | [TUF](https://takeuforward.org/data-structure/frog-jump-dp-4/) |

---

## 1️⃣2️⃣ Backtracking & Recursion

**Prerequisites:** Recursion, understanding of decision trees, pruning strategies, base case identification

**Why next:** Backtracking problems test your ability to explore all possibilities efficiently. Amazon asks these in combination with strings/arrays.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Subsets | Medium | [LC 78](https://leetcode.com/problems/subsets/) | [TUF](https://takeuforward.org/data-structure/power-set-print-all-the-possible-subsequences-of-the-string/) |
| 2 | Permutations | Medium | [LC 46](https://leetcode.com/problems/permutations/) | [TUF](https://takeuforward.org/data-structure/print-all-permutations-of-a-string-array/) |
| 3 | Combination Sum | Medium | [LC 39](https://leetcode.com/problems/combination-sum/) | [TUF](https://takeuforward.org/data-structure/combination-sum-1/) |
| 4 | Generate Parentheses | Medium | [LC 22](https://leetcode.com/problems/generate-parentheses/) | [NeetCode](https://neetcode.io/problems/generate-parentheses) |
| 5 | Letter Combinations of Phone Number | Medium | [LC 17](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | [NeetCode](https://neetcode.io/problems/letter-combinations-of-a-phone-number) |
| 6 | Word Search | Medium | [LC 79](https://leetcode.com/problems/word-search/) | [TUF](https://takeuforward.org/data-structure/word-search-leetcode/) |
| 7 | Palindrome Partitioning | Medium | [LC 131](https://leetcode.com/problems/palindrome-partitioning/) | [TUF](https://takeuforward.org/data-structure/palindrome-partitioning/) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 8 | Subsets II | Medium | [LC 90](https://leetcode.com/problems/subsets-ii/) | [TUF](https://takeuforward.org/data-structure/subset-ii-print-all-the-unique-subsets/) |
| 9 | Permutations II | Medium | [LC 47](https://leetcode.com/problems/permutations-ii/) | [NeetCode](https://neetcode.io/problems/permutations-ii) |
| 10 | Combination Sum II | Medium | [LC 40](https://leetcode.com/problems/combination-sum-ii/) | [TUF](https://takeuforward.org/data-structure/combination-sum-ii-find-all-unique-combinations/) |
| 11 | Restore IP Addresses | Medium | [LC 93](https://leetcode.com/problems/restore-ip-addresses/) | [NeetCode](https://neetcode.io/problems/restore-ip-addresses) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 12 | N-Queens | Hard | [LC 51](https://leetcode.com/problems/n-queens/) | [TUF](https://takeuforward.org/data-structure/n-queen-problem-return-all-distinct-solutions-to-the-n-queens-puzzle/) |
| 13 | Sudoku Solver | Hard | [LC 37](https://leetcode.com/problems/sudoku-solver/) | [TUF](https://takeuforward.org/data-structure/sudoku-solver/) |
| 14 | Word Search II | Hard | [LC 212](https://leetcode.com/problems/word-search-ii/) | [NeetCode](https://neetcode.io/problems/search-for-word-ii) |

---

## 1️⃣3️⃣ Greedy

**Prerequisites:** Sorting, understanding of local vs global optimality, interval problems

**Why next:** Greedy problems appear in Amazon OAs and onsite rounds. They test your ability to identify when greedy works.

### 🔴 Tier A — Must Do

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | Jump Game | Medium | [LC 55](https://leetcode.com/problems/jump-game/) | [NeetCode](https://neetcode.io/problems/jump-game) |
| 2 | Jump Game II | Medium | [LC 45](https://leetcode.com/problems/jump-game-ii/) | [NeetCode](https://neetcode.io/problems/jump-game-ii) |
| 3 | Gas Station | Medium | [LC 134](https://leetcode.com/problems/gas-station/) | [NeetCode](https://neetcode.io/problems/gas-station) |
| 4 | Non-overlapping Intervals | Medium | [LC 435](https://leetcode.com/problems/non-overlapping-intervals/) | [NeetCode](https://neetcode.io/problems/non-overlapping-intervals) |
| 5 | Minimum Number of Arrows to Burst Balloons | Medium | [LC 452](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | [NeetCode](https://neetcode.io/problems/minimum-number-of-arrows-to-burst-balloons) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 6 | Queue Reconstruction by Height | Medium | [LC 406](https://leetcode.com/problems/queue-reconstruction-by-height/) | [NeetCode](https://neetcode.io/problems/queue-reconstruction-by-height) |
| 7 | Car Pooling | Medium | [LC 1094](https://leetcode.com/problems/car-pooling/) | [NeetCode](https://neetcode.io/problems/car-pooling) |
| 8 | Hand of Straights | Medium | [LC 846](https://leetcode.com/problems/hand-of-straights/) | [NeetCode](https://neetcode.io/problems/hand-of-straights) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 9 | Candy | Hard | [LC 135](https://leetcode.com/problems/candy/) | [NeetCode](https://neetcode.io/problems/candy) |
| 10 | Split Array into Consecutive Subsequences | Medium | [LC 659](https://leetcode.com/problems/split-array-into-consecutive-subsequences/) | [LeetCode Discuss](https://leetcode.com/problems/split-array-into-consecutive-subsequences/solutions/) |

---

## 1️⃣4️⃣ Design-Based Coding Questions (OOD / LLD / Data Structure Design)

> **Important for SDE-1/AUTA:** Amazon frequently asks design-based coding questions where you implement a data structure or a small system. These are NOT full system design (that's SDE-2+), but rather Object-Oriented Design (OOD) or Low-Level Design (LLD) implemented in code. For freshers, expect at least one of these.

**Prerequisites:** OOP concepts (classes, interfaces, encapsulation), hash maps, linked lists, understanding of time complexity trade-offs

### 🔴 Tier A — Must Do (Asked Very Frequently)

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 1 | LRU Cache | Medium | [LC 146](https://leetcode.com/problems/lru-cache/) | [TUF](https://takeuforward.org/data-structure/implement-lru-cache/) |
| 2 | Min Stack | Medium | [LC 155](https://leetcode.com/problems/min-stack/) | [TUF](https://takeuforward.org/data-structure/implement-min-stack-o2n-and-on-space-complexity/) |
| 3 | Design HashMap | Easy | [LC 706](https://leetcode.com/problems/design-hashmap/) | [NeetCode](https://neetcode.io/problems/design-hashmap) |
| 4 | Design Linked List | Medium | [LC 707](https://leetcode.com/problems/design-linked-list/) | [NeetCode](https://neetcode.io/problems/design-linked-list) |
| 5 | Implement Queue using Stacks | Easy | [LC 232](https://leetcode.com/problems/implement-queue-using-stacks/) | [NeetCode](https://neetcode.io/problems/implement-queue-using-stacks) |
| 6 | Implement Stack using Queues | Easy | [LC 225](https://leetcode.com/problems/implement-stack-using-queues/) | [NeetCode](https://neetcode.io/problems/implement-stack-using-queues) |
| 7 | Serialize and Deserialize Binary Tree | Hard | [LC 297](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | [TUF](https://takeuforward.org/data-structure/serialize-and-deserialize-binary-tree/) |

### 🟡 Tier B — Strong Add-On

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 8 | LFU Cache | Hard | [LC 460](https://leetcode.com/problems/lfu-cache/) | [LeetCode Discuss](https://leetcode.com/problems/lfu-cache/solutions/) |
| 9 | Design Circular Queue | Medium | [LC 622](https://leetcode.com/problems/design-circular-queue/) | [NeetCode](https://neetcode.io/problems/design-circular-queue) |
| 10 | Design Hit Counter | Medium | [LC 362](https://leetcode.com/problems/design-hit-counter/) | [LeetCode Discuss](https://leetcode.com/problems/design-hit-counter/solutions/) |
| 11 | Design Browser History | Medium | [LC 1472](https://leetcode.com/problems/design-browser-history/) | [LeetCode Discuss](https://leetcode.com/problems/design-browser-history/solutions/) |
| 12 | BST Iterator | Medium | [LC 173](https://leetcode.com/problems/binary-search-tree-iterator/) | [TUF](https://takeuforward.org/data-structure/implement-binary-search-tree-iterator/) |
| 13 | Find Median from Data Stream | Hard | [LC 295](https://leetcode.com/problems/find-median-from-data-stream/) | [TUF](https://takeuforward.org/data-structure/median-in-a-stream-of-integers/) |
| 14 | Design Twitter | Medium | [LC 355](https://leetcode.com/problems/design-twitter/) | [NeetCode](https://neetcode.io/problems/design-twitter-feed) |

### 🟢 Tier C — Optional Perfection

| # | Problem | Difficulty | LeetCode | Learn / Understand |
|---|---------|-----------|----------|-------------------|
| 15 | Maximum Frequency Stack | Hard | [LC 895](https://leetcode.com/problems/maximum-frequency-stack/) | [NeetCode](https://neetcode.io/problems/maximum-frequency-stack) |
| 16 | Design Underground System | Medium | [LC 1396](https://leetcode.com/problems/design-underground-system/) | [LeetCode Discuss](https://leetcode.com/problems/design-underground-system/solutions/) |
| 17 | Time Based Key-Value Store | Medium | [LC 981](https://leetcode.com/problems/time-based-key-value-store/) | [NeetCode](https://neetcode.io/problems/time-based-key-value-store) |
| 18 | Design Add and Search Words | Medium | [LC 211](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | [NeetCode](https://neetcode.io/problems/design-word-search-data-structure) |

### 🏗️ OOD / LLD Questions (Asked in Amazon Interviews for Freshers)

These are scenario-based design questions where you write actual classes and code:

| # | Design Problem | What to Focus On | Reference |
|---|---------------|-----------------|-----------|
| 1 | Parking Lot System | Classes, enums, vehicle types, slot allocation | [GFG](https://www.geeksforgeeks.org/design-parking-lot-using-object-oriented-principles/) |
| 2 | Library Management System | Book, Member, Librarian classes, borrow/return flow | [GFG](https://www.geeksforgeeks.org/design-a-library-management-system/) |
| 3 | Vending Machine | State pattern, item selection, payment handling | [GFG](https://www.geeksforgeeks.org/design-a-vending-machine/) |
| 4 | Amazon Locker System | Locker sizes, package assignment, OTP verification | [Educative](https://www.educative.io/courses/grokking-the-object-oriented-design-interview) |
| 5 | Online Shopping Cart | Product, Cart, Order, Payment classes | [GFG](https://www.geeksforgeeks.org/design-an-online-shopping-system-like-amazon/) |

---

## 📊 Summary Statistics

| Tier | Description | Total Problems | Priority |
|------|-------------|---------------|----------|
| 🔴 Tier A | Must Do — Leave Nothing | ~95 problems | Do ALL of these first |
| 🟡 Tier B | Strong Add-On — Increases Chances | ~75 problems | Do after completing Tier A |
| 🟢 Tier C | Optional Perfection — Makes You Perfect | ~55 problems | Do if time permits |

**Total: ~225 curated problems** (covering the top 300 most-asked Amazon SDE-1 questions, deduplicated and organized)

---

## 📚 Recommended Learning Resources

| Resource | Best For | Link |
|----------|---------|------|
| Take U Forward (Striver's SDE Sheet) | DSA concepts + video explanations | [takeuforward.org](https://takeuforward.org/strivers-a2z-dsa-course/strivers-a2z-dsa-course-sheet-2/) |
| NeetCode 150 | Pattern-based problem solving | [neetcode.io](https://neetcode.io/) |
| LeetCode Amazon Tag | Company-specific problems | [leetcode.com/company/amazon](https://leetcode.com/company/amazon/) |
| GeeksforGeeks Amazon SDE Sheet | Interview experiences + solutions | [geeksforgeeks.org](https://www.geeksforgeeks.org/amazon-sde-sheet-interview-questions-and-answers/) |
| Amazon Top 300 (LeetCode Discuss) | Curated onsite question list (2022-2025) | [LC Discuss](https://leetcode.com/discuss/post/7479312/top-300-most-asked-dsa-questions-for-ama-c656/) |

---

> **Pro Tips for Amazon SDE-1 / AUTA Interview:**
> 1. Always explain your approach BEFORE coding. Amazon values communication.
> 2. Start with brute force, then optimize. Show your thought process.
> 3. Handle edge cases explicitly — empty inputs, single elements, overflow.
> 4. State time and space complexity for every solution.
> 5. Write clean, production-quality code — proper variable names, no shortcuts.
> 6. For design questions, ask clarifying questions first. Don't jump into code.
> 7. Practice on an actual IDE (not just LeetCode editor) — Amazon uses a shared code editor.
> 8. Every round includes Leadership Principle questions — prepare STAR format stories.

---

*Sources: LeetCode Discuss (Amazon SDE-1 2022-2025 reports), GeeksforGeeks interview experiences, Take U Forward, NeetCode, and multiple Amazon interview preparation guides. Content was rephrased for compliance with licensing restrictions.*
