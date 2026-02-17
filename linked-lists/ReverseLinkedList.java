class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class ReverseLinkedList {
    
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        
        return prev;
    }
    
    public static void main(String[] args) {
        ReverseLinkedList solution = new ReverseLinkedList();
        int passed = 0;
        int total = 0;
        
        // Test case 1: Empty list
        if (solution.reverseList(null) == null) passed++;
        total++;
        
        // Test case 2: Single node
        ListNode single = new ListNode(1);
        ListNode result2 = solution.reverseList(single);
        if (result2.val == 1 && result2.next == null) passed++;
        total++;
        
        // Test case 3: Two nodes [1,2] -> [2,1]
        ListNode two1 = new ListNode(1);
        ListNode two2 = new ListNode(2);
        two1.next = two2;
        ListNode result3 = solution.reverseList(two1);
        if (result3.val == 2 && result3.next.val == 1 && result3.next.next == null) passed++;
        total++;
        
        // Test case 4: Three nodes [1,2,3] -> [3,2,1]
        ListNode three1 = new ListNode(1);
        ListNode three2 = new ListNode(2);
        ListNode three3 = new ListNode(3);
        three1.next = three2;
        three2.next = three3;
        ListNode result4 = solution.reverseList(three1);
        if (result4.val == 3 && result4.next.val == 2 && result4.next.next.val == 1 && result4.next.next.next == null) passed++;
        total++;
        
        // Test cases 5-54: Various lengths
        for (int len = 1; len <= 50; len++) {
            ListNode head = new ListNode(1);
            ListNode curr = head;
            for (int i = 2; i <= len; i++) {
                curr.next = new ListNode(i);
                curr = curr.next;
            }
            
            ListNode reversed = solution.reverseList(head);
            
            // Verify reversed order
            boolean valid = true;
            curr = reversed;
            for (int i = len; i >= 1; i--) {
                if (curr == null || curr.val != i) {
                    valid = false;
                    break;
                }
                curr = curr.next;
            }
            if (valid && curr == null) passed++;
            total++;
        }
        
        System.out.println("=== Reverse Linked List Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo example
        System.out.println("\n=== Demo Example ===");
        ListNode demo1 = new ListNode(1);
        ListNode demo2 = new ListNode(2);
        ListNode demo3 = new ListNode(3);
        ListNode demo4 = new ListNode(4);
        ListNode demo5 = new ListNode(5);
        demo1.next = demo2;
        demo2.next = demo3;
        demo3.next = demo4;
        demo4.next = demo5;
        
        System.out.print("Input: [1,2,3,4,5] -> Output: [");
        ListNode demoResult = solution.reverseList(demo1);
        ListNode temp = demoResult;
        while (temp != null) {
            System.out.print(temp.val);
            if (temp.next != null) System.out.print(",");
            temp = temp.next;
        }
        System.out.println("]");
    }
}