Custom Data Structures (Java)
Educational project where I implemented standard data structures from scratch. The main rule: zero use of java.util.* (except for the Iterator interface).
Project Overview
The goal was to build basic collections to understand their inner workings, complexity, and memory management. Everything starts from a custom MyList<T> interface.  
The Basics: Physical Structures
Implemented two ways to store data in memory:
• MyArrayList: A classic dynamic array. It handles resizing automatically when the capacity is reached. Great for random access (O(1)), but slow when inserting/removing in the middle because of element shifting.  
• MyLinkedList: A doubly-linked list where each node points to its neighbors. It uses head and tail pointers for fast operations at both ends.  
Choosing the Right Base (Logic)
The assignment required choosing the most efficient underlying structure for each data type:  
• MyStack → MyLinkedList: I used a linked list here because a stack only cares about the "top." Adding or removing the head node is a simple O(1) operation.  
• MyQueue → MyLinkedList: For a queue, you need to add to the back and pull from the front. With head and tail pointers, both are O(1) in a linked list. In an array, removing the first element would force a full shift of all other items.  
• MyMinHeap → MyArrayList: Heaps are all about index math (parent = (i-1)/2). An array is perfect for this because we can jump to any "node" instantly.  
How to Test
1. Compile: javac src/*.java -d out
2. Run: java -cp out Main
The Main class runs a full test suite for every method, checking both logic and edge cases.
