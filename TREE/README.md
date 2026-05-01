# TREE Practice Problems

## Problem 1: Tree Terminology Identification

Given organizational tree:

```text
        CEO
       /   \
     CTO   CFO
    /  \     \
 Dev Lead    HR
  /    \
Dev1  Dev2
```

### Answers

**a) Leaf nodes**

Leaf nodes are nodes with no children:

- `Dev1`
- `Dev2`
- `HR`

**b) Height of the tree**

Height is the number of edges on the longest path from the root to a leaf.

Longest path:

```text
CEO -> CTO -> Dev Lead -> Dev1
```

Height = `3`

**c) Depth of `Dev Lead`**

Depth is the number of edges from the root to the node.

Path:

```text
CEO -> CTO -> Dev Lead
```

Depth = `2`

**d) Ancestors of `Dev1`**

Ancestors are all nodes on the path from root to the parent of the node:

- `CEO`
- `CTO`
- `Dev Lead`

**e) Degree of `CTO`**

Degree of a node is the number of children it has.

`CTO` has one child: `Dev Lead`.

Degree of `CTO` = `1`

## Problem 2: Traversal Application

Given file system tree:

```text
        root
       /    \
    home    var
    /  \      \
 user docs   log
 /
config
```

### Answers

**a) Traversal for alphabetical order in a BST**

Use **inorder traversal**.

In a Binary Search Tree, inorder traversal visits nodes in sorted order.

**b) Traversal to calculate total directory size**

Use **postorder traversal**.

Reason: calculate sizes of child directories first, then add them to the parent directory.

**c) Traversal to create backup from root**

Use **preorder traversal**.

Reason: copy the parent directory first, then copy its child directories and files.

**d) Traversals**

Inorder traversal:

```text
config, user, home, docs, root, var, log
```

Preorder traversal:

```text
root, home, user, config, docs, var, log
```

Postorder traversal:

```text
config, user, docs, home, log, var, root
```

**e) Postorder traversal for safe deletion**

Postorder deletes children before parents. This is safe for directories because a directory should be empty before it is deleted.

Deletion order:

```text
config -> user -> docs -> home -> log -> var -> root
```

## Problem 3: BST Construction and Validation

Insert ISBN numbers in this order:

```text
50, 30, 70, 20, 40, 60, 80, 10, 25
```

### Answers

**a) Resulting BST**

```text
          50
        /    \
      30      70
     /  \    /  \
   20   40  60  80
  /  \
10   25
```

**b) Comparisons when searching for ISBN `25`**

```text
25 < 50  -> go left
25 < 30  -> go left
25 > 20  -> go right
25 == 25 -> found
```

Search path:

```text
50 -> 30 -> 20 -> 25
```

**c) Inorder traversal**

```text
10, 20, 25, 30, 40, 50, 60, 70, 80
```

The result is sorted, so the BST ordering is correct.

**d) BST validation**

Given tree:

```text
        50
       /  \
     30    70
    / \   /  \
  20  65 60  80
```

This is **not a valid BST**.

Reason: `65` is in the left subtree of `50`, but every node in the left subtree of `50` must be less than `50`. Since `65 > 50`, it violates the BST property.

**e) Height of completely skewed BST**

For `9` nodes, a completely skewed BST has height:

```text
9 - 1 = 8
```

Balanced tree height from part (a):

```text
50 -> 30 -> 20 -> 10
```

Height = `3`

Comparison:

- Balanced BST height: `3`
- Completely skewed BST height: `8`

The balanced BST gives faster search because its height is much smaller.

## Problem 4: BST Operations

Initial BST:

```text
        15
       /  \
     10    20
    / \   /  \
   8  12 17  25
```

### Answers

**a) Delete node `10`**

Node `10` has two children: `8` and `12`.

Use inorder successor: smallest node in the right subtree of `10`.

Right subtree of `10`:

```text
12
```

Inorder successor = `12`

Steps:

1. Replace `10` with `12`.
2. Delete the original `12` node from the right subtree.

BST after deletion:

```text
        15
       /  \
     12    20
    /     /  \
   8     17  25
```

**b) Insert roll number `14`**

Steps:

```text
14 < 15 -> go left
14 > 12 -> go right
```

Insert `14` as right child of `12`.

Updated BST:

```text
        15
       /  \
     12    20
    / \   /  \
   8  14 17  25
```

**c) Insert roll number `9`**

Steps:

```text
9 < 15 -> go left
9 < 12 -> go left
9 > 8  -> go right
```

Insert `9` as right child of `8`.

Updated BST:

```text
        15
       /  \
     12    20
    / \   /  \
   8  14 17  25
    \
     9
```

**d) Find students with roll numbers between `10` and `20`**

Use a modified **inorder traversal with range pruning**.

Reason:

- Inorder traversal returns BST values in sorted order.
- If current node is less than `10`, skip its left subtree.
- If current node is greater than `20`, skip its right subtree.

Efficient result:

```text
12, 14, 15, 17, 20
```

**e) Time complexity for searching roll number `25`**

Best case:

```text
O(1)
```

This happens if the target is at the root.

Worst case:

```text
O(h)
```

where `h` is the height of the tree.

For a balanced BST:

```text
O(log n)
```

For a skewed BST:

```text
O(n)
```

In this specific tree, path to `25` is:

```text
15 -> 20 -> 25
```

It takes `3` node checks.

## Problem 5: Expression Tree Evaluation

Expression:

```text
(3 + 5) * (8 - 2)
```

Expression tree:

```text
        *
       / \
      +   -
     / \ / \
    3  5 8  2
```

### Answers

**a) Postorder traversal**

Postorder means:

```text
Left -> Right -> Root
```

Traversal:

```text
3 5 + 8 2 - *
```

This is postfix notation:

```text
35+82-*
```

Postfix places the operator after its operands.

**b) Inorder traversal with parentheses**

Inorder means:

```text
Left -> Root -> Right
```

Traversal with parentheses:

```text
((3 + 5) * (8 - 2))
```

This represents the original infix expression.

**c) Preorder traversal**

Preorder means:

```text
Root -> Left -> Right
```

Traversal:

```text
* + 3 5 - 8 2
```

This is prefix notation:

```text
*+35-82
```

Prefix places the operator before its operands.

**d) Evaluate expression using postorder and stack**

Algorithm:

1. Scan the postfix expression from left to right.
2. If the symbol is an operand, push it onto the stack.
3. If the symbol is an operator, pop two operands.
4. Apply the operator.
5. Push the result back onto the stack.
6. After scanning all symbols, the stack top is the final answer.

For:

```text
3 5 + 8 2 - *
```

Evaluation:

```text
3 + 5 = 8
8 - 2 = 6
8 * 6 = 48
```

Final result:

```text
48
```

**e) Expression tree for `a * b + c / d - e`**

Using normal operator precedence, the expression is:

```text
((a * b) + (c / d)) - e
```

Expression tree:

```text
          -
        /   \
       +     e
      / \
     *   /
    / \ / \
   a  b c  d
```

Inorder traversal:

```text
(((a * b) + (c / d)) - e)
```

Preorder traversal:

```text
- + * a b / c d e
```

Postorder traversal:

```text
a b * c d / + e -
```

