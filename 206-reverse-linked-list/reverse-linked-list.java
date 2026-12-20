class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode fast = head;
        ListNode pre = null;
        ListNode cur = null;
        while(fast!= null){
            cur = fast;
            fast = fast.next;
            cur.next = pre;
            pre = cur;
        }
        
     return pre ;
    }
}   
        // ListNode temp = head;
        // if(head == null) return head;
        // ArrayList<ListNode> list = new ArrayList<>();
        // while(temp != null){
        //     list.add(temp);
        //     temp = temp.next;
        // }
        // int n = list.size();
        // for(int i =n-1; i>=1; i--){
        //     list.get(i).next = list.get(i-1);
        // }
        // list.get(0).next = null;
//         // return list.get(n-1);

//     }
// }