# Springboot_Problem
Longest Valid Parentheses:-

Problem Statement
Given a string containing only '(' and ')', find the length of the longest valid (well-formed) parentheses substring.
_________________________________________________________________________________________________________________________

Approach:
>>>>>>This problem is solved using the Stack Data Structure in Java.

Logic:-
Create a stack to store indexes.
Push -1 initially as the base index.
If the character is (, push its index.
If the character is ), pop the stack.
If the stack becomes empty, push the current index.
Otherwise, calculate the valid substring length using i - stack.peek().
Update the maximum length.
Java Implementation

The solution is implemented in Main.java.
Example Test Cases
Input	Output
1.    "(()"	2
2.    ")()())"	4
3.    ""	0

Complexity Analysis
Time Complexity: O(n)
Space Complexity: O(n)

Language:-
1.Java
2.Data Structure Used
3.Stack
