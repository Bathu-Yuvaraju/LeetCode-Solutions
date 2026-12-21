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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode randomNode = new ListNode(-100);
        ListNode anotherRandomNode = randomNode;
        while(list1 !=null && list2 !=null)
        {
            if(list1.val<= list2.val)
            {
                randomNode.next = list1;
                list1 = list1.next;
                randomNode = randomNode.next;
            }
            else if (list2.val<=list1.val)
            {
                randomNode.next = list2;
                list2 = list2.next;
                randomNode = randomNode.next;
            }
        }
        if(list1==null)
        {
            randomNode.next = list2;
        }
        else if (list2 == null)
        {
            randomNode.next = list1;
        }
        return anotherRandomNode.next;
        }
        
    }