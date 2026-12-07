/* Definition of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class Solution {
    public Node sortedInsert(Node head, int key) {
       Node nnode=new Node(key);
       if(head==null||key<head.data ){
           nnode.next=head;
           return nnode;
       }
       Node temp=head;
       while(temp.next!=null && temp.next.data<key){
           temp=temp.next;
       }
       nnode.next=temp.next;
       temp.next=nnode;
        return head;
    }
}