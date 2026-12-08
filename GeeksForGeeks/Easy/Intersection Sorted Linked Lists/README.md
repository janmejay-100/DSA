# Intersection Sorted Linked Lists

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/intersection-of-two-sorted-linked-lists/1?source=explore)

## Solved On
08 Dec 2026 at 07:48 pm

<h2><a href="https://www.geeksforgeeks.org/problems/intersection-of-two-sorted-linked-lists/1?source=explore">Intersection Sorted Linked Lists</a></h2><h3>Difficulty Level: Easy</h3><hr><div class="pointer-events-none -mt-px h-px translate-y-(--scroll-root-safe-area-inset-bottom)" aria-hidden="true">
<div class="pointer-events-none -mt-px h-px translate-y-(--scroll-root-safe-area-inset-bottom)" aria-hidden="true"><span style="font-size: 14pt;">Given two singly linked lists <strong>head1</strong> and<strong> head2</strong>, where both lists are sorted in increasing order, find their intersection and create a new linked list containing all the common elements.</span></div>
<ul>
<li class="pointer-events-none -mt-px h-px translate-y-(--scroll-root-safe-area-inset-bottom)" aria-hidden="true"><span style="font-size: 14pt;">If an element occurs multiple times in both lists, it should appear in the intersection as many times as it occurs in both lists.</span></li>
<li class="pointer-events-none -mt-px h-px translate-y-(--scroll-root-safe-area-inset-bottom)" aria-hidden="true"><span style="font-size: 14pt;">The original linked lists should not be modified.</span></li>
</ul>
</div>
<div class="pointer-events-none -mt-px h-px translate-y-(--scroll-root-safe-area-inset-bottom)" aria-hidden="true"><span style="font-size: 18px;"><strong>Examples:</strong></span></div>
<pre><span style="font-size: 18px;"><strong>Input: </strong>head1 = 1 -&gt; 2 -&gt; 3 -&gt; 4 -&gt; 6, head2 = 2 -&gt; 4 -&gt; 6 -&gt; 8
<strong>Output: </strong>2 -&gt; 4-&gt; 6<strong>
Explanation: </strong>For the given two linked list, 2, 4 and 6 are the elements in the intersection.<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933513/Web/Other/blobid1_1788765514.webp" width="404" height="170"><br></span></pre>
<pre><span style="font-size: 18px;"><strong style="font-size: 18px;">Input: </strong><span style="font-size: 18px;">head1 = 1 -&gt; 2 -&gt; 2 -&gt; 3 -&gt; 4, head2 = 2 -&gt; 2 -&gt; 2 -&gt; 4 -&gt; 5
</span><strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">2 -&gt; 2 -&gt; 2 -&gt; 3 -&gt; 4<br></span><strong style="font-size: 18px;">Explanation: </strong><span style="font-size: 18px;">For the given two linked list, 2, 2 and 4 are the elements in the intersection.<br><img style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;" src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933513/Web/Other/blobid0_1788765296.webp" width="389" height="182"></span></span></pre>