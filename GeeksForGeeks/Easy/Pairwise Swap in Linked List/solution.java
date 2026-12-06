/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};*/

class Solution {
    public Node pairwiseSwap(Node head) {
        Node temp=head;
        while(temp!=null && temp.next!=null){
            Node first=temp;
            Node second=temp.next;
            int st=first.data;
            first.data=second.data;
            second.data=st;
            temp=temp.next.next;
        }
        return head;
    }
    
}