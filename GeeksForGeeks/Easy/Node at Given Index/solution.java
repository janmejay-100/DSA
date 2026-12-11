/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public int getNode(Node head, int k) {
        int i=1;
        int cnt=countLL(head);
        Node temp=head;
        while(temp!=null && i<=cnt){
            if(i==k){
                return temp.data;
            }
            temp=temp.next;
            i++;
        }
        return -1;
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