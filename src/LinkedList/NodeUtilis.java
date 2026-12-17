package LinkedList;


public class NodeUtilis {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode node = head;

        while(node!=null&& node.next!=null){
            if(node.val==node.next.val){
                node.next=node.next.next;
            }else{
                node=node.next;
            }
        }
        return head;
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                temp.next = list1;
                list1 = list1.next;
            }
            else {
                temp.next = list2;
                list2 = list2.next;
            }

            temp = temp.next;
        }

        if (list1 != null) {
            temp.next = list1;
        }

        if (list2 != null) {
            temp.next = list2;
        }

        return dummy.next;

    }

    public boolean hasCycle(ListNode head) {
        ListNode slowNode= head;
        ListNode fastNode= head;

        while(fastNode!=null && fastNode.next!=null){
            fastNode=fastNode.next.next;
            slowNode=slowNode.next;
            if(fastNode==slowNode){
                return true;
            }
        }

        return false;
    }

    public int lengthOfCycle(ListNode head){
        ListNode slowNode= head;
        ListNode fastNode= head;
        int length=0;

        while(fastNode!=null && fastNode.next!=null){
            fastNode=fastNode.next.next;
            slowNode=slowNode.next;
            if(fastNode==slowNode){
                do{
                    slowNode=slowNode.next;
                    length++;
                }while (slowNode!=fastNode);
                return length;
            }
        }

        return length;
    }

    public ListNode detectCycle(ListNode head) {
        ListNode slowNode= head;
        ListNode fastNode= head;
        int length=0;
        //1)first find the cycle length
        while(fastNode!=null && fastNode.next!=null){
            fastNode=fastNode.next.next;
            slowNode=slowNode.next;
            if(fastNode==slowNode){
                do{
                    slowNode=slowNode.next;
                    length++;
                }while (slowNode!=fastNode);
                break;
            }
        }

        // 2) If there is no cycle, return null
        if (length == 0) {
            return null;
        }

        //2) move second pointer till l distance
        ListNode first=head;
        ListNode second=head;
        while(length>0){
            second=second.next;
            length--;
        }

        //3 move both node they will meet at starting node
        while(first!=second){
            first=first.next;
            second=second.next;
        }

        return first;
    }

    public static boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        do {
            slow = sumOfSquare(slow);
            fast = sumOfSquare(sumOfSquare(fast));
        } while (slow != fast);

        if (slow == 1) {
            return true;
        }
        return false;
    }

    private static int sumOfSquare(int n) {
        int ans = 0;
        while (n > 0) {
            int remainder = n % 10;
            ans += remainder * remainder;
            n = n / 10;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println("is happy"+isHappy(1));
    }

    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

}
