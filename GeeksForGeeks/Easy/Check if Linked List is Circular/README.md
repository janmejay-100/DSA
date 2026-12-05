# Check if Linked List is Circular

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/circular-linked-list/1?source=explore)

## Solved On
05 Dec 2026 at 11:35 am

<h2><a href="https://www.geeksforgeeks.org/problems/circular-linked-list/1?source=explore">Check if Linked List is Circular</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 14pt;">Given the <strong>head</strong> of a singly linked list, returns <strong>true </strong>if the linked list is circular &amp; <strong>false </strong>if it is not circular. </span><span style="font-size: 14pt;">A linked list is called circular if it is not NULL terminated and all nodes are connected in the form of a cycle.&nbsp;</span></p><p><span style="font-size: 14pt;"><strong>Note:</strong> Linked list should not contain any inner loop and a empty linked list is always a circular linked list.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input: </strong>head = [2, 4, 6, 7, 5]<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933223/Web/Other/blobid0_1793447561.webp" height="100"><br><strong>Output: </strong>true<br><strong>Explanation: </strong>As shown in figure the first and last node is connected, i.e. 5 --&gt; 2<br></span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>head = [2, 4, 6, 7, 5, 1]<br></span><span style="font-size: 14pt;"><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933223/Web/Other/blobid1_1793447573.webp" height="100"> <br><strong>Output: </strong>false<br><strong>Explanation: </strong>As shown in figure this is not a circular linked list.</span></pre>