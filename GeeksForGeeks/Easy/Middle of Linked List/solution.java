/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        int n=countLL(head);
        int i=1;
        Node temp=head;
        n=(n/2)+1;
        while(i!=n){
            temp=temp.next;
            i++;
        }
        return temp.data;
        
    }
    int countLL(Node head){
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
}