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
    public ListNode mergeNodes(ListNode head) {
        ListNode ans=new ListNode();
        ListNode StoredHead=ans;
        while(head!=null){
            if(head.val==0){
                ans.next=new ListNode();
                ans=ans.next;
            }else{
                ans.val+=head.val;
            }
            head=head.next;
        }
        ans=StoredHead.next;
        while(ans.next.next!=null){
            ans=ans.next;
        }
        ans.next=null;
        return StoredHead.next;
    }
}