/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        if(head==null){
            return null;
        }
        if(x==1){
            return head.next;
        }
        int i=1;
        Node temp=head;
        while(temp!=null && i<x-1){
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return head;
    }
}