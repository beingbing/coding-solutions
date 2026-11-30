# key-pair5616

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T15:23:50.956Z  

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    boolean twoSum(int[] a, int target) {
        Set<Integer> seen = new HashSet<>(a.length);

        for (int value : a) {
            if (seen.contains(target - value)) return true;
            seen.add(value);
        }

        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/key-pair5616/1)