/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0) return head;
        ArrayList<ListNode> AL=new ArrayList();
        while(head!=null){
            AL.add(head);
            head=head.next;
        }
        if(AL.size()==k || k%AL.size()==0) return AL.getFirst();
        k=k%AL.size();
        AL.get(AL.size()-k-1).next=null;
        ListNode StoredHead=AL.get(AL.size()-k);
        AL.getLast().next=AL.getFirst();
        return StoredHead;
    }
}