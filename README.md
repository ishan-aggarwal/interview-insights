# Interview Insights

Questions, experiences, and practical solutions for technical interviews.

The repository is organized into three major parts:

## `learn_dsa`

Data structures and algorithms, organized by difficulty and module.

| # | Problem                                            | Key observation                                                                                                                                   | Time&nbsp;Complexity | Space&nbsp;Complexity | Links                                                                                                               |
|--:|----------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------|:--------------------:|:---------------------:|---------------------------------------------------------------------------------------------------------------------|
| 1 | Maximum subarray sum                               | A negative running sum cannot improve a future subarray, so restart at the next element.                                                          |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c1/_001_MaxSubArraySum.java)              |
| 2 | Continuous sum query                               | Use a difference array: add the donation at `L`, subtract it immediately after `R`, then use prefix sums to calculate each beggar's final amount. |      `O(A + Q)`      |        `O(A)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c1/_003_ContinuousSumQuery.java)          |
| 3 | Continuous sum query — suffix updates              | Store each donation at its starting index `L`; a prefix sum propagates it through the suffix.                                                     |      `O(A + Q)`      |        `O(A)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c1/_002_ContinuousSumQuerySuffix.java)    |
| 4 | Trapping rain water                                | The water above each bar is limited by the shorter of the tallest bars to its left and right.                                                     |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c1/_004_TrappingRainWater.java)           |
| 5 | Search in a row-wise and column-wise sorted matrix | Start at a corner: eliminate a row or column after each comparison with the target.                                                               |      `O(M + N)`      |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c2/_005_SearchRowColumnSortedMatrix.java) |
| 6 | Find the row with the maximum number of ones     | Start at the top-right corner and move left across ones or down to the next row; each pointer moves in one direction only.                       |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c2/_006_FindRowWithMaxOnes.java)        |
| 7 | Print boundary elements                         | Traverse the top, right, bottom, and left edges for `N - 1` elements each so corners are not duplicated.                                        |        `O(N)`        |        `O(N)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c2/_007_PrintBoundaryElements.java)   |
| 8 | Spiral matrix                                   | Process one layer at a time, traversing its four sides clockwise and moving inward by two rows and columns.                                    |        `O(N^2)`      |        `O(N^2)`       | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c2/_008_SpiralMatrix.java)            |
| 9 | Sum of all submatrices                          | Count how many submatrices contain each cell using top-left and bottom-right corner choices, then sum each cell's contribution.               |      `O(R * C)`       |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c2/_009_SumOfAllSubmatrices.java)    |
| 10 | Merge sorted overlapping intervals             | Compare each interval with the active merged interval; extend its end when they overlap, otherwise store it and start a new interval.       |        `O(N)`        |        `O(N)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c3/_010_MergeSortedOverlappingIntervals.java) |
| 11 | Insert and merge interval                      | Sorted, non-overlapping input allows one pass: copy intervals before the overlap, expand the merged range, then append the remaining intervals. |        `O(N)`        |        `O(N)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c3/_011_InsertAndMergeInterval.java)      |
| 12 | First missing positive                        | The answer is in `1..N+1`; replace irrelevant values, mark present values in-place, then return the first unmarked position.               |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c3/_012_FirstMissingPositive.java)        |
| 13 | Bitwise operations                            | Apply masks with shifts, AND, OR, and XOR to inspect, set, clear, toggle, count, and isolate bits in constant time per operation.       |        `O(1)`*       |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c4/_013_BitwiseOperations.java)          |
| 14 | Find the unique number                       | XOR cancels equal pairs because `x ^ x = 0`, leaving the one unpaired value; one pass gives `O(N)` time and `O(1)` space.                |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c5/_014_FindUniqueNumber.java)            |
| 15 | Find unique number among triplicates         | Count each of the 32 bit positions; repeated values contribute multiples of three, so non-multiple counts reconstruct the unique value. |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c5/_015_FindUniqueNumberAmongTriplicates.java) |
| 16 | Find two unique numbers                      | XOR cancels pairs; a set bit in the combined XOR partitions the array so each unique value can be recovered independently.             |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c5/_016_FindTwoUniqueNumbers.java)          |
| 17 | Maximum pairwise bitwise AND                 | Greedily test bits from most to least significant; keep a bit only when at least two candidates contain it, preserving the best pair prefix. |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c5/_017_MaximumPairwiseBitwiseAnd.java)   |
| 18 | Count maximum bitwise AND pairs              | Filter candidates by feasible bits from most to least significant, then count the remaining pairs using `K * (K - 1) / 2`.          |        `O(N)`        |        `O(1)`         | [Solution](src/main/java/com/interviewinsights/learn_dsa/advanced/module1/c5/_018_CountMaximumBitwiseAndPairs.java) |

\* Individual mask operations are `O(1)`; counting set bits takes `O(K)`, where `K` is the number of set bits.

The maximum subarray solution also includes a variant that returns the start and end indices of the best subarray.

## `learn_java`

Java language features and examples.

| Topic              | Resources                                                                                                                                                                                                                                                                                                                                                           |
|--------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Records            | [Notes](src/main/java/com/interviewinsights/learn_java/records/records.md) / [Employee record](src/main/java/com/interviewinsights/learn_java/records/EmployeeRecord.java) / [Equivalent class](src/main/java/com/interviewinsights/learn_java/records/EmployeeClass.java) / [Example test](src/main/java/com/interviewinsights/learn_java/records/RecordTest.java) |
| Switch expressions | [Notes](src/main/java/com/interviewinsights/learn_java/switch_expressions/switch_expressions.md)                                                                                                                                                                                                                                                                    |

## `company_interviews`

Company-specific interview questions and solutions. Current examples are from MongoDB interviews:

| Topic               | Problem statement                                                                                                                                        | Solution                                                                                                                                                                                                                                                                                                                                                              |
|---------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Inverted index      | [Question](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_inverted_index/problem_inverted_index.md)                           | [Java implementation](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_inverted_index/InvertedIndex.java)                                                                                                                                                                                                                                    |
| Legacy data cleanup | [Question](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_legacy_data_cleanup/mongodb_question_2_legacy_data_cleanup_java.md) | [Java implementation](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_legacy_data_cleanup/RecordParserV1.java)                                                                                                                                                                                                                              |
| LRU cache           | N/A                                                                                                                                                      | [Java implementation](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_lru_cache/LRUCache.java)                                                                                                                                                                                                                                              |
| Versioned store     | [Question](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_versioned_store/mongodb_question_1_versioned_store.md)              | [V1](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_versioned_store/VersionedStoreV1.java) / [V2](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_versioned_store/VersionedStoreV2.java) / [V3](src/main/java/com/interviewinsights/company_interviews/mongodb/_1_coding/_versioned_store/VersionedStoreV3.java) |

## Build

This project uses [Apache Maven](https://maven.apache.org/) and requires Java **21** or newer.

```bash
mvn verify
mvn -q exec:java -Dexec.mainClass=com.interviewinsights.Application
```

In IntelliJ IDEA, reload the Maven project and run `Application` from the gutter next to `main`.
