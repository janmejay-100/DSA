/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/
class Solution {
    public Node removeDuplicates(Node head) {
       Set<Integer> set=new HashSet<>();
       Node curr=head;
       Node prev=null;
       while(curr!=null){
           if(set.contains(curr.data)){
               prev.next=curr.next;
           }else{
               set.add(curr.data);
               prev=curr;
           }
           curr=curr.next;
       }
       return head;
    }
}