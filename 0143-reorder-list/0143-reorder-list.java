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
    public void reorderList(ListNode head) {
        ArrayList<ListNode> AL=new ArrayList();
        ListNode StoredHead=head;
        while(head!=null){
            AL.add(head);
            head=head.next;
        }
        int i=0,j=AL.size()-1;
        AL.get(i).next=AL.get(j);
        ListNode LastNode=AL.get(j);
        while(i<=j){
            LastNode.next=AL.get(i);
            LastNode=LastNode.next;
            LastNode.next=AL.get(j);
            LastNode=LastNode.next;
            LastNode.next=null;
            i++;
            j--;
        }
        head=StoredHead;
    }
}