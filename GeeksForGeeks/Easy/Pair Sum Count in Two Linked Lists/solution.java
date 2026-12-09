/*Structure of a link list node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class Solution {
    public int countPairs(Node head1, Node head2, int x) {
        Set<Integer> set=new HashSet<>();
        int cnt=0;
        Node temp=head2;
        while(temp!=null){
            set.add(temp.data);
            temp=temp.next;
        }
        temp=head1;
        while(temp!=null){
            int val=x-temp.data;
            if(set.contains(val)){
                cnt++;
            }
            temp=temp.next;
        }
        return cnt;
    }
}