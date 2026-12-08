/* Structure of a Linked list Node
 class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node findIntersection(Node head1, Node head2) {
       Node dumm=new Node(-1);
       Node curr=dumm;
       Node temp1=head1;
       Node temp2=head2;
       while(temp1!=null && temp2!=null){
           if(temp1.data==temp2.data){
               curr.next=new Node(temp1.data);
               curr=curr.next;
               temp1=temp1.next;
               temp2=temp2.next;
           }else if(temp1.data<temp2.data){
               temp1=temp1.next;
           }else{
               temp2=temp2.next;
           }
       }
        return dumm.next;
    }
}