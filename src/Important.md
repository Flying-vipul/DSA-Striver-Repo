# Java Competitive Programming Cheat Sheet
## Mathematics, Number Theory, Bit Manipulation & Java CP Tricks

A practical reference for solving DSA and competitive programming problems in Java.

**Main principle:** Prefer exact integer arithmetic over floating-point arithmetic. Use `long` whenever calculations can exceed the `int` range, and watch for integer overflow even when the final answer is supposed to fit.

---

# Part 1: Division, Rounding & Modulo

## 1.1 Ceiling Division — Round Up

Ceiling division returns the smallest integer greater than or equal to the mathematical quotient.

**For non-negative `a` and positive `b`:**

```java
(a + b - 1) / b
```

Examples:

```java
7 / 3  ->  3
6 / 3  ->  2
```

Using ceiling division:

```java
(7 + 3 - 1) / 3 = 3
(6 + 3 - 1) / 3 = 2
```

**Overflow-safe version:**

```java
a == 0 ? 0 : (a - 1) / b + 1
```

Use this when `a + b - 1` might overflow.

**For numbers that can be negative:**

```java
Math.ceilDiv(a, b);
```

Available in Java 18+.

Example:

```java
Math.ceilDiv(7, 3);   // 3
Math.ceilDiv(-7, 2);  // -3
```

Remember: ceiling means rounding towards positive infinity.

## 1.2 Floor Division — Round Down

Java's normal integer division truncates towards zero, not towards negative infinity.

**Trap:**

```java
-7 / 2 = -3
```

Mathematical floor division should give `-4`.

**Correct Java method:**

```java
Math.floorDiv(-7, 2);  // -4
Math.floorDiv(7, 2);   // 2
```

Use `Math.floorDiv(a, b)` whenever negative numbers are involved and you need mathematical floor division.

## 1.3 Positive Modulo — Avoid Negative Remainders

Java's `%` operator can return a negative remainder.

**Trap:**

```java
-7 % 3 = -1
```

But positive modulo should return `2`.

**Formula:**

```java
((x % m) + m) % m
```

**Java built-in:**

```java
Math.floorMod(x, m);
```

Example:

```java
Math.floorMod(-7, 3);  // 2
Math.floorMod(7, 3);   // 1
```

When `m > 0`, the result is always in the range `[0, m - 1]`.

## 1.4 Snap a Number to a Multiple of K

Assumptions: `x >= 0` and `k > 0`.

**Snap down — greatest multiple of K not exceeding X:**

```java
(x / k) * k
```

Example:

```java
x = 14, k = 5

(14 / 5) * 5 = 10
```

**Snap up — smallest multiple of K greater than or equal to X:**

```java
((x + k - 1) / k) * k
```

Example:

```java
x = 14, k = 5

((14 + 5 - 1) / 5) * 5 = 15
```

For potentially negative `x`, with `k > 0`:

```java
// Snap down
Math.floorDiv(x, k) * k;

// Snap up
Math.ceilDiv(x, k) * k;
```

Remember that the final multiplication can still overflow.

## 1.5 Exact Integer Floor Square Root

Find the largest integer `r` such that:

```text
r * r <= n
```

Avoid directly trusting `Math.sqrt()` for large integers. A `double` cannot represent every integer exactly above `2^53`.

Use `Math.sqrt()` only as an initial estimate, then correct the answer using integer division.

**Java implementation:**

```java
static long floorSqrt(long n) {
    if (n < 0) {
        throw new IllegalArgumentException("Negative input");
    }

    if (n < 2) {
        return n;
    }

    long r = (long) Math.sqrt((double) n);

    // Correct an estimate that is too small.
    while (r + 1 <= n / (r + 1)) {
        r++;
    }

    // Correct an estimate that is too large.
    while (r > n / r) {
        r--;
    }

    return r;
}
```

**Why use division instead of multiplication?**

Avoid:

```java
r * r <= n
```

Because `r * r` can overflow.

Use:

```java
r <= n / r
```

This avoids multiplication overflow.

## 1.6 Exact Floor Log2

Find the largest integer `p` such that:

```text
2^p <= n
```

Never use `Math.log(n) / Math.log(2)` when an exact integer answer is needed.

**For positive int:**

```java
31 - Integer.numberOfLeadingZeros(n)
```

**For positive long:**

```java
63 - Long.numberOfLeadingZeros(n)
```

Example:

```text
n = 8

Binary representation: 1000
Number of leading zeros in a 32-bit int: 28

31 - 28 = 3

Therefore, floor(log2(8)) = 3.
```

## 1.7 Exact Ceiling Log2

Find the smallest integer `p` such that:

```text
2^p >= n
```

For `n >= 1`:

**For int:**

```java
32 - Integer.numberOfLeadingZeros(n - 1)
```

**For long:**

```java
64 - Long.numberOfLeadingZeros(n - 1)
```

Examples:

```text
n = 4

n - 1 = 3
Binary: 11

ceil(log2(4)) = 2
```

```text
n = 5

n - 1 = 4
Binary: 100

ceil(log2(5)) = 3
```

---

# Part 2: Modular Arithmetic

## 2.1 Common Modulo Values

Two very common modulo values in competitive programming are:

```java
static final long MOD1 = 1_000_000_007L;
static final long MOD2 = 998_244_353L;
```

Both are prime numbers.

**Golden rule:**

Take modulo during calculations. Do not wait until the very end, because intermediate values may overflow.

For standard modular multiplication, use `long`.

## 2.2 Modular Addition

Mathematical formula:

```text
(a + b) % M
```

Safe Java implementation, including negative inputs:

```java
static long addMod(long a, long b, long mod) {
    long x = Math.floorMod(a, mod);
    long y = Math.floorMod(b, mod);

    return (x + y) % mod;
}
```

## 2.3 Modular Subtraction

Java's `%` can produce a negative result.

**Formula:**

```text
((a % M) - (b % M) + M) % M
```

Safe implementation:

```java
static long subtractMod(long a, long b, long mod) {
    long x = Math.floorMod(a, mod);
    long y = Math.floorMod(b, mod);

    return (x - y + mod) % mod;
}
```

The `+ mod` prevents a negative modular answer.

## 2.4 Modular Multiplication

**Formula:**

```text
(a * b) % M
```

Java:

```java
static long multiplyMod(long a, long b, long mod) {
    long x = Math.floorMod(a, mod);
    long y = Math.floorMod(b, mod);

    return (x * y) % mod;
}
```

For `MOD = 1_000_000_007` or `998_244_353`, multiplying two normalized residues fits in a Java `long`.

For arbitrary large moduli, use a different overflow-safe multiplication technique.

**Important:** If two `int` values may produce a large product, cast before multiplying:

```java
long result = 1L * a * b;
```

Not:

```java
long result = a * b; // int multiplication happens first!
```

## 2.5 Modular Division — Fermat's Little Theorem

You cannot directly divide under modulo.

For a prime modulus `M`, if `b` is not divisible by `M`:

```text
a / b (mod M)
=
(a % M) * inverse(b) % M
```

Using Fermat's Little Theorem:

```text
b^(-1) % M = b^(M - 2) % M
```

Therefore:

```java
long answer = (a % MOD
        * modPow(b, MOD - 2, MOD)) % MOD;
```

This works only when:

- `MOD` is prime.
- `b % MOD != 0`.

## 2.6 Binary Exponentiation — Fast Modular Power

Calculate:

```text
base^exp % mod
```

Instead of multiplying the base `exp` times, use binary exponentiation.

**Java implementation:**

```java
static long modPow(long base, long exp, long mod) {
    if (mod <= 0 || exp < 0) {
        throw new IllegalArgumentException("Invalid input");
    }

    long result = 1 % mod;
    base = Math.floorMod(base, mod);

    while (exp > 0) {

        // If the current exponent bit is 1.
        if ((exp & 1) == 1) {
            result = (result * base) % mod;
        }

        // Square the base.
        base = (base * base) % mod;

        // Divide exponent by 2.
        exp >>= 1;
    }

    return result;
}
```

**Time complexity:**

```text
O(log exp)
```

**Memory complexity:**

```text
O(1)
```

This implementation assumes multiplying two residues fits in `long`, which is true for the common competitive programming moduli above.

---

# Part 3: Copy-to-Notebook Formulas — Sums & Counting

## 3.1 Arithmetic Formulas

### Sum of First N Natural Numbers

```text
1 + 2 + 3 + ... + n

= n * (n + 1) / 2
```

Java:

```java
long sum = 1L * n * (n + 1) / 2;
```

### Sum from L to R (Inclusive)

```text
l + (l + 1) + ... + r

= (number of terms) * (first term + last term) / 2

= (r - l + 1) * (l + r) / 2
```

### Sum of Squares

```text
1² + 2² + 3² + ... + n²

= n * (n + 1) * (2 * n + 1) / 6
```

### Sum of First N Odd Numbers

```text
1 + 3 + 5 + ... + (2n - 1)

= n * n
= n²
```

### Sum of First N Even Numbers

```text
2 + 4 + 6 + ... + 2n

= n * (n + 1)
```

### Geometric Progression

For:

```text
a, ar, ar², ar³, ... 
```

With `n` terms:

```text
Sum = a * (r^n - 1) / (r - 1)
```

For `r != 1`.

When `r = 1`:

```text
Sum = a * n
```

For large powers or modular questions, use binary exponentiation. Avoid calculating enormous intermediate powers directly.

### Arithmetic Progression — Number of Terms

For:

```text
start, start + step, start + 2 * step, ..., end
```

When `step > 0` and `end >= start`:

```text
Number of terms = (end - start) / step + 1
```

---

## 3.2 Counting Formulas — Six Important Patterns

These formulas appear frequently in array, prefix sum, mathematics and combinatorics problems.

### 1. Numbers in an Inclusive Range

```text
[l, r]

Count = r - l + 1
```

Example:

```text
[3, 7]

Count = 7 - 3 + 1 = 5
```

### 2. Numbers in a Half-Open Range

```text
[l, r)

Count = r - l
```

The left endpoint is included; the right endpoint is excluded.

### 3. Multiples of K in [L, R]

For `l >= 1` and `k > 0`:

```text
Count = r / k - (l - 1) / k
```

Example:

```text
Multiples of 3 in [4, 10]

= 10 / 3 - 3 / 3
= 3 - 1
= 2
```

The multiples are:

```text
6, 9
```

### 4. Odd Numbers in [L, R]

For `l >= 0` and `r >= l`:

```text
Count = (r + 1) / 2 - l / 2
```

Example:

```text
Odd numbers in [3, 7]

= (7 + 1) / 2 - 3 / 2
= 4 - 1
= 3
```

The numbers are:

```text
3, 5, 7
```

### 5. Total Number of Subarrays

For an array of length `n`:

```text
Total subarrays = n * (n + 1) / 2
```

Java:

```java
long count = 1L * n * (n + 1) / 2;
```

### 6. Total Number of Pairs

Number of pairs `(i, j)` satisfying `i < j`:

```text
Pairs = n * (n - 1) / 2
```

Java:

```java
long pairs = 1L * n * (n - 1) / 2;
```

## 3.3 Subarrays Containing a Particular Index

For an array of length `n`, the number of subarrays containing index `i` (0-indexed) is:

```text
(i + 1) * (n - i)
```

**Why?**

- There are `i + 1` choices for the starting index.
- There are `n - i` choices for the ending index.

Multiply the choices:

```text
(i + 1) * (n - i)
```

Example:

```text
Array = [10, 20, 30, 40]

n = 4
i = 1
```

Starting positions:

```text
0 or 1 = 2 choices
```

Ending positions:

```text
1, 2 or 3 = 3 choices
```

Total:

```text
2 * 3 = 6 subarrays
```

---

# Part 4: Number Theory & Distance Tricks

## 4.1 Greatest Common Divisor (GCD)

GCD is the largest positive integer that divides both numbers.

Use the Euclidean algorithm.

**Java implementation:**

```java
static long gcd(long a, long b) {

    // Assumes non-negative inputs.
    while (b != 0) {
        long temp = a % b;
        a = b;
        b = temp;
    }

    return a;
}
```

Example:

```text
gcd(12, 18) = 6
gcd(10, 15) = 5
gcd(7, 9) = 1
```

For negative inputs, normalize signs carefully. `Math.abs(Long.MIN_VALUE)` cannot be represented as a positive `long`.

## 4.2 Least Common Multiple (LCM)

Formula:

```text
LCM(a, b) = (a * b) / GCD(a, b)
```

**Overflow-safer order:**

```text
LCM(a, b) = (a / GCD(a, b)) * b
```

Java:

```java
static long lcm(long a, long b) {

    if (a == 0 || b == 0) {
        return 0;
    }

    return (a / gcd(a, b)) * b;
}
```

Dividing first reduces the risk of overflow, but the final result can still exceed `long`.

## 4.3 The Shift-Array GCD Trick

Adding the same number `x` to every array element does not change the differences between elements.

Therefore:

```text
gcd(a[0] + x, a[1] + x, a[2] + x, ...)
```

Can be rewritten as:

```text
gcd(
    a[0] + x,
    |a[1] - a[0]|,
    |a[2] - a[0]|,
    ...
)
```

This can turn an entire array GCD problem into a GCD of the first updated element and the differences.

Watch out for overflow when subtracting extreme `long` values.

## 4.4 Two Consecutive Numbers

Two consecutive integers always have GCD equal to `1`.

```text
gcd(a, a + 1) = 1
```

This is useful in number theory and divisibility problems.

## 4.5 Choosing the Best Target Point

Two common optimization patterns:

**Minimize the sum of absolute differences:**

```text
|x[0] - c| + |x[1] - c| + ...
```

Choose the **median**.

For an even number of values, any point between the two middle sorted values minimizes the sum.

**Minimize the sum of squared differences:**

```text
(x[0] - c)² + (x[1] - c)² + ...
```

Choose the **mean (average)**.

If `c` must be an integer, choose an integer nearest to the mean.

## 4.6 Maximum Manhattan Distance — 2D Shortcut

For points `(x, y)`, Manhattan distance is:

```text
|x1 - x2| + |y1 - y2|
```

Transform every point into:

```text
u = x + y
v = x - y
```

Then the maximum Manhattan distance across all pairs is:

```text
max(
    max(u) - min(u),
    max(v) - min(v)
)
```

Instead of comparing every pair of points, maintain only:

```text
minimum u
maximum u
minimum v
maximum v
```

This makes the maximum-distance calculation linear in the number of points.

## 4.7 Digit Count

For positive integers:

```java
int count = 0;

while (n > 0) {
    n /= 10;
    count++;
}
```

For zero:

```text
Digit count = 1
```

This loop is reliable for large `long` values and avoids floating-point rounding issues associated with `Math.log10()`.

---

# Part 5: Bit Manipulation — Essential Tricks

## 5.1 The Five Basics

**Important:** For `long`, always use `1L << i`, not `1 << i`.

### 1. Check Odd or Even

```java
(n & 1) == 1  // Odd
(n & 1) == 0  // Even
```

This also works for negative signed integers.

### 2. Check Whether Bit I Is Set

```java
((x >> i) & 1) == 1
```

For long:

```java
((x >> i) & 1L) == 1L
```

### 3. Set Bit I to 1

```java
x | (1 << i)
```

For long:

```java
x | (1L << i)
```

### 4. Clear Bit I to 0

```java
x & ~(1 << i)
```

For long:

```java
x & ~(1L << i)
```

### 5. Flip Bit I

```java
x ^ (1 << i)
```

For long:

```java
x ^ (1L << i)
```

For a `long`, valid bit positions are `0` through `63`.

## 5.2 Two Magic Bit Patterns

### Pattern 1: Keep Only the Rightmost Set Bit

```java
x & -x
```

Example:

```text
12 = 1100

-12 in two's complement ends in 0100

12 & -12 = 0100 = 4
```

Result: The rightmost `1` bit remains, and all other bits become zero.

### Pattern 2: Remove the Rightmost Set Bit

```java
x & (x - 1)
```

Example:

```text
12 = 1100
11 = 1011

1100 & 1011 = 1000

Result = 8
```

This is useful for counting set bits and checking powers of two.

## 5.3 Check Whether a Number Is a Power of Two

A positive power of two contains exactly one set bit.

Formula:

```java
x > 0 && (x & (x - 1)) == 0
```

Examples:

```text
1  = 0001  -> true
2  = 0010  -> true
4  = 0100  -> true
8  = 1000  -> true
10 = 1010  -> false
```

## 5.4 Four Useful Java Built-ins

These methods are available in both `Integer` and `Long` versions.

| Operation | int | long |
|---|---|---|
| Count set bits | `Integer.bitCount(x)` | `Long.bitCount(x)` |
| Highest set bit | `Integer.highestOneBit(x)` | `Long.highestOneBit(x)` |
| Trailing zero count | `Integer.numberOfTrailingZeros(x)` | `Long.numberOfTrailingZeros(x)` |
| Leading zero count | `Integer.numberOfLeadingZeros(x)` | `Long.numberOfLeadingZeros(x)` |

Examples:

```java
Integer.bitCount(12);                 // 2
Integer.highestOneBit(13);            // 8
Integer.numberOfTrailingZeros(12);   // 2
Integer.numberOfLeadingZeros(8);     // 28
```

## 5.5 Bonus Competitive Programming Shortcuts

### Check Whether Two Numbers Have Opposite Signs

For signed `int`:

```java
(a ^ b) < 0
```

For signed `long`:

```java
(a ^ b) < 0L
```

When neither number is zero, a negative result means their signs differ.

### Iterate Over All Non-Zero Submasks of M

```java
for (int s = m; s > 0; s = (s - 1) & m) {
    // Process submask s
}
```

This visits every non-zero submask of `m`.

If you also need the zero submask, process it separately after the loop.

### Addition Identities Using XOR, AND and OR

Two useful identities:

```text
a + b = (a ^ b) + 2 * (a & b)
```

And:

```text
a + b = (a | b) + (a & b)
```

Example:

```text
a = 5 = 0101
b = 3 = 0011

a ^ b = 6
a & b = 1
a | b = 7

5 + 3 = 6 + 2 * 1
      = 7 + 1
      = 8
```

### XOR of Numbers from 1 to N

The result repeats in a pattern of four.

| `n % 4` | XOR of `1 ^ 2 ^ ... ^ n` |
|---|---|
| 0 | `n` |
| 1 | `1` |
| 2 | `n + 1` |
| 3 | `0` |

Java:

```java
static int xor1ToN(int n) {

    switch (n % 4) {
        case 0:
            return n;

        case 1:
            return 1;

        case 2:
            return n + 1;

        default:
            return 0;
    }
}
```

### XOR of Numbers in a Range [L, R]

Use prefix XOR:

```text
XOR(L, R) = prefixXor(R) ^ prefixXor(L - 1)
```

Where `prefixXor(n)` is the XOR of all numbers from `1` to `n`.

---

# Part 6: Java — Don't Get Trapped

These are common Java-specific mistakes that can cause wrong answers, overflow or time-limit errors.

## 6.1 Never Subtract in a Sorting Comparator

**Wrong:**

```java
(a, b) -> a - b
```

Why?

If one number is very negative and another is very positive, subtraction can overflow and produce an incorrect comparison.

**Correct:**

```java
(a, b) -> Integer.compare(a, b)
```

For `long`:

```java
(a, b) -> Long.compare(a, b)
```

For descending order:

```java
(a, b) -> Integer.compare(b, a)
```

## 6.2 Arrays.sort(int[]) and Adversarial Inputs

Java primitive-array sorting implementations commonly use Dual-Pivot Quicksort.

On some competitive programming platforms, specially constructed inputs can cause poor performance.

Possible alternatives when this is a known issue:

**Option 1: Shuffle the primitive array before sorting.**

Use Fisher-Yates random shuffling.

**Option 2: Use wrapper arrays.**

```java
Integer[] arr;
Arrays.sort(arr);
```

Object-array sorting uses TimSort, which has `O(n log n)` worst-case time complexity.

**Trade-off:** `Integer[]` requires boxing and more memory.

Do not shuffle blindly in every problem. Use this technique when adversarial sorting inputs are a known concern.

## 6.3 Math.abs(Integer.MIN_VALUE) Trap

**Wrong assumption:**

```java
Math.abs(Integer.MIN_VALUE)
```

Returns a positive value.

**Actual result:**

```text
-2147483648
```

This happens because the positive counterpart cannot fit inside an `int`.

**Correct:**

```java
long value = Math.abs((long) x);
```

Casting to `long` before applying `Math.abs()` avoids the `int` overflow.

Similarly, `Math.abs(Long.MIN_VALUE)` cannot produce a positive `long`.

## 6.4 Safe Infinity Values

**Avoid:**

```java
int INF = Integer.MAX_VALUE;
```

Adding two large infinity values may overflow.

**Common choices:**

```java
int INF = 1_000_000_000;

long LINF = Long.MAX_VALUE / 4;
```

For many shortest-path and DP problems, these are convenient sentinel values.

Always ensure that your maximum valid answer and additions remain safely below the chosen infinity.

## 6.5 Safe Midpoint in Binary Search

**Risky:**

```java
int mid = (l + r) / 2;
```

`l + r` can overflow.

**Use:**

```java
int mid = l + ((r - l) >>> 1);
```

For `long`:

```java
long mid = l + ((r - l) >>> 1);
```

This version works for ordered signed bounds (`l <= r`) and avoids signed overflow in the midpoint calculation.

## 6.6 Negative Right Shift

Java's arithmetic right shift preserves the sign bit.

Example:

```java
-3 >> 1  // -2
-3 / 2   // -1
```

Why?

- Right shift moves bits and preserves the sign.
- Integer division truncates towards zero.

Use the shift operators when you actually need bit-level operations, not as a replacement for division when negative values matter.

**Arithmetic right shift:**

```java
x >> i
```

**Unsigned right shift:**

```java
x >>> i
```

Unsigned right shift fills the new leftmost positions with zeros.

## 6.7 Clamp a Value Inside a Range

Java 21+:

```java
Math.clamp(value, min, max);
```

Alternative for older Java versions:

```java
Math.max(min, Math.min(max, value));
```

The result stays within `[min, max]`.

## 6.8 Arrays.binarySearch() When an Element Is Missing

Java's `Arrays.binarySearch()` returns:

- An index when the element is found.
- `-(insertionPoint) - 1` when the element is not found.

You can recover the insertion position using:

```java
int pos = ~result;
```

Example:

```java
int[] arr = {1, 3, 5, 7};

int result = Arrays.binarySearch(arr, 4);

if (result < 0) {
    int insertionPoint = ~result;
}
```

The insertion position tells you where the missing element belongs to preserve sorted order.

**Important:** For duplicate values, `Arrays.binarySearch()` does not guarantee the first or last matching index.

Implement your own `lowerBound()` or `upperBound()` when duplicates matter.

## 6.9 ASCII Character Tricks

### Convert a Digit Character to an Integer

```java
int digit = c - '0';
```

Example:

```java
'7' - '0' = 7
```

### Convert a Lowercase Letter to 0–25

```java
int value = c - 'a';
```

Example:

```java
'a' -> 0
'b' -> 1
'z' -> 25
```

### Flip Uppercase and Lowercase

```java
char flipped = (char) (c ^ 32);
```

Works for ASCII English letters.

### Wrap an Alphabet Shift

For lowercase letters, including negative shifts:

```java
char result = (char) (
    'a' + ((c - 'a' + k) % 26 + 26) % 26
);
```

This wraps the character around the alphabet.

---

# Part 7: Time Complexity — Competitive Programming Rules

The following are rough guidelines for a problem with approximately a one-second time limit. Actual performance depends on the language, hardware, JVM, implementation and number of operations inside each loop.

**Very rough simple-operation budget:**

```text
10^7 to 10^8 operations
```

Do not treat this as a guaranteed limit.

## 7.1 Common Input-Size Guidelines

| Input size | Often acceptable complexity to consider |
|---|---|
| `n <= 20` | `O(2^n)` or carefully optimized exponential DP |
| `n <= 500` | `O(n^3)` may be possible |
| `n <= 5,000` | `O(n^2)` may be possible |
| `n <= 200,000` | `O(n log n)` is a common target |
| `n <= 1,000,000` | Usually aim for `O(n)` or near-linear |

These are heuristics, not strict guarantees. Always inspect constraints, test cases and constant factors.

## 7.2 Java Input/Output for Competitive Programming

For large inputs, prefer:

```java
BufferedReader
StringBuilder
```

Avoid:

```java
Scanner
```

for very large input because it is generally slower.

Also avoid:

```java
System.out.println()
```

inside large loops.

Instead, build the output:

```java
StringBuilder sb = new StringBuilder();

for (int i = 0; i < n; i++) {
    sb.append(arr[i]).append('\n');
}

System.out.print(sb);
```

For extremely large input, a custom fast scanner using `BufferedInputStream` can be useful.

---

# Part 8: Quick Revision — Most Important Formulas

Keep this section for last-minute revision before contests and coding interviews.

| Concept | Formula / Java method |
|---|---|
| Ceiling division (positive) | `(a + b - 1) / b` |
| Overflow-safe ceiling division | `a == 0 ? 0 : (a - 1) / b + 1` |
| Ceiling division (general) | `Math.ceilDiv(a, b)` |
| Floor division | `Math.floorDiv(a, b)` |
| Positive modulo | `Math.floorMod(a, m)` |
| Snap down | `(x / k) * k` |
| Snap up | `((x + k - 1) / k) * k` |
| Floor log2 (int) | `31 - Integer.numberOfLeadingZeros(n)` |
| Floor log2 (long) | `63 - Long.numberOfLeadingZeros(n)` |
| Ceil log2 (int) | `32 - Integer.numberOfLeadingZeros(n - 1)` |
| Sum 1 to n | `n * (n + 1) / 2` |
| Sum of squares | `n * (n + 1) * (2 * n + 1) / 6` |
| Sum of first n odd numbers | `n * n` |
| Sum of first n even numbers | `n * (n + 1)` |
| Multiples of k in [l, r] | `r / k - (l - 1) / k` |
| Total subarrays | `n * (n + 1) / 2` |
| Total pairs | `n * (n - 1) / 2` |
| Subarrays containing index i | `(i + 1) * (n - i)` |
| GCD | Euclidean algorithm |
| LCM | `(a / gcd(a, b)) * b` |
| Rightmost set bit | `x & -x` |
| Remove rightmost set bit | `x & (x - 1)` |
| Power of two | `x > 0 && (x & (x - 1)) == 0` |
| Count set bits | `Integer.bitCount(x)` |
| XOR prefix | Pattern based on `n % 4` |
| Safe comparator | `Integer.compare(a, b)` |
| Safe absolute value of int | `Math.abs((long) x)` |
| Safe midpoint | `l + ((r - l) >>> 1)` |
| Binary search insertion point | `~result` |

**Overflow reminder:** Use `1L *` before multiplication whenever two `int` values could produce a large result.

---

# Part 9: How to Actually Memorize This Cheat Sheet

Do not try to memorize every formula at once. Learn the concepts through problems.

## Stage 1 — Core Integer Mathematics

First, copy these into your notebook:

- Ceiling division and floor division.
- Positive modulo.
- Floor square root and log2.
- Modular addition, subtraction and multiplication.
- Binary exponentiation.
- Sum and counting formulas.

Test the tricky cases manually, especially negative modulo, negative floor division, square root correction and modular inverse.

## Stage 2 — Number Theory

Practice:

- GCD and LCM.
- Divisibility.
- Prime numbers and factorization.
- GCD of array differences.
- Median and mean optimization.
- Manhattan distance transformation.

## Stage 3 — Bit Manipulation

Learn the five fundamental operations.

Then practice:

- Power of two.
- Counting set bits.
- XOR patterns.
- Submask enumeration.
- Bitmask DP.

## Stage 4 — Java-Specific Traps

Before submitting solutions, check:

- Is `int` large enough, or should I use `long`?
- Can any multiplication overflow before assignment?
- Can subtraction in my comparator overflow?
- Could `Math.abs()` encounter `Integer.MIN_VALUE`?
- Am I using `/` when I actually need `Math.floorDiv()`?
- Could a negative modulo result break the logic?
- Is my midpoint overflow-safe?
- Is my input/output efficient enough?

## Final Rule

**Do not memorize formulas without understanding when they apply.**

For every formula, know:

1. What problem does it solve?
2. What are its assumptions?
3. Can it overflow?
4. Does it work with negative numbers?
5. What is its time complexity?

The goal is to recognize the pattern immediately while solving a problem, not just remember a formula during revision.

---

**Reference: Java API version notes**

- `Math.ceilDiv()` — available since Java 18.
- `Math.clamp()` — available since Java 21.

Official documentation:
- https://docs.oracle.com/en/java/javase/18/docs/api/java.base/java/lang/Math.html
- https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html