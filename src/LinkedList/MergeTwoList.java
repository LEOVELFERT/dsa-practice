package LinkedList;

public class MergeTwoList {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null) {  // 1) If either list is empty, return the other list
            return list1 == null ? list2 : list1;
        }
        ListNode res = list1.val < list2.val ? list1 : list2;   // 2) Identify the smallest first node as the result's head

        if (res == list1) {       // 3) Move the selected list pointer to its next node
            list1 = list1.next;
        } else {
            list2 = list2.next;
        }

        ListNode temp = res;      // 4) Temporary pointer to build the merged list

        while (list1 != null && list2 != null) {     // 5) Compare and merge nodes while both lists have elements

            if (list1.val < list2.val) {
                temp.next = list1;         // 6) Attach the smaller node from list1
                list1 = list1.next;

            } else {
                temp.next = list2;          // 7) Attach the smaller node from list2
                list2 = list2.next;
            }
            temp = temp.next;            // 8) Move temp to the newly attached node
        }
        temp.next = (list1 != null) ? list1 : list2;       // 9) Attach the remaining nodes from either list
        return res;            // 10) Return the head of the merged list
    }
}