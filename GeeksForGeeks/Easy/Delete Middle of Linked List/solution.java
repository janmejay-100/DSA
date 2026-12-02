/* Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node deleteMid(Node head) {
        if (head == null || head.next == null) {
                   return null;
            }
        int n=countLL(head);
        n=n/2;
        int i=1;
        Node temp=head;
        while(i!=n){
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return head;
    }
    public int countLL(Node head){
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
}