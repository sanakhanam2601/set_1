09 Subarray Given Sum

Sample output:
Subarray: 2 3 7

Explanation:
Use a sliding window. Expand the end pointer and add values. If the sum exceeds the target, move start forward and subtract values. This works because the question specifies positive integers.
