class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}

public class LinkedListCycle {
    
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;
        
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            
            if (slow == fast) {
                return true;
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        LinkedListCycle solution = new LinkedListCycle();
        int passed = 0;
        int total = 0;
        
        // Test case 1: Empty list
        if (solution.hasCycle(null) == false) passed++;
        total++;
        
        // Test case 2: Single node, no cycle
        ListNode single = new ListNode(1);
        if (solution.hasCycle(single) == false) passed++;
        total++;
        
        // Test case 3: Single node with cycle
        ListNode singleCycle = new ListNode(1);
        singleCycle.next = singleCycle;
        if (solution.hasCycle(singleCycle) == true) passed++;
        total++;
        
        // Test case 4: Two nodes, no cycle
        ListNode two1 = new ListNode(1);
        ListNode two2 = new ListNode(2);
        two1.next = two2;
        if (solution.hasCycle(two1) == false) passed++;
        total++;
        
        // Test case 5: Two nodes with cycle
        ListNode twoC1 = new ListNode(1);
        ListNode twoC2 = new ListNode(2);
        twoC1.next = twoC2;
        twoC2.next = twoC1;
        if (solution.hasCycle(twoC1) == true) passed++;
        total++;
        
        // Test case 6: [3,2,0,-4] with cycle at position 1
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;
        if (solution.hasCycle(n1) == true) passed++;
        total++;
        
        // Test cases 7-56: Various lengths without cycles
        for (int len = 1; len <= 50; len++) {
            ListNode head = new ListNode(1);
            ListNode curr = head;
            for (int i = 2; i <= len; i++) {
                curr.next = new ListNode(i);
                curr = curr.next;
            }
            if (solution.hasCycle(head) == false) passed++;
            total++;
        }
        
        System.out.println("=== Linked List Cycle Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: [3,2,0,-4], pos=1 -> Output: " + solution.hasCycle(n1) + " (cycle exists)");
        System.out.println("Input: [1,2], pos=-1 -> Output: " + solution.hasCycle(two1) + " (no cycle)");
    }
}