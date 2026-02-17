class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class MergeTwoSortedLists {
    
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        
        curr.next = (list1 != null) ? list1 : list2;
        
        return dummy.next;
    }
    
    public static void main(String[] args) {
        MergeTwoSortedLists solution = new MergeTwoSortedLists();
        int passed = 0;
        int total = 0;
        
        // Test case 1: Both empty
        if (solution.mergeTwoLists(null, null) == null) passed++;
        total++;
        
        // Test case 2: One empty
        ListNode single = new ListNode(1);
        ListNode result2 = solution.mergeTwoLists(null, single);
        if (result2.val == 1 && result2.next == null) passed++;
        total++;
        
        // Test case 3: [1,2,4] and [1,3,4] -> [1,1,2,3,4,4]
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);
        
        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);
        
        ListNode result3 = solution.mergeTwoLists(l1, l2);
        int[] expected3 = {1, 1, 2, 3, 4, 4};
        boolean valid3 = true;
        ListNode curr = result3;
        for (int val : expected3) {
            if (curr == null || curr.val != val) {
                valid3 = false;
                break;
            }
            curr = curr.next;
        }
        if (valid3 && curr == null) passed++;
        total++;
        
        // Test case 4: Different lengths
        ListNode short1 = new ListNode(1);
        short1.next = new ListNode(3);
        
        ListNode long1 = new ListNode(2);
        long1.next = new ListNode(4);
        long1.next.next = new ListNode(5);
        long1.next.next.next = new ListNode(6);
        
        ListNode result4 = solution.mergeTwoLists(short1, long1);
        int[] expected4 = {1, 2, 3, 4, 5, 6};
        boolean valid4 = true;
        curr = result4;
        for (int val : expected4) {
            if (curr == null || curr.val != val) {
                valid4 = false;
                break;
            }
            curr = curr.next;
        }
        if (valid4 && curr == null) passed++;
        total++;
        
        // Test cases 5-54: Various combinations
        for (int i = 0; i < 50; i++) {
            // Create two sorted lists
            ListNode list1 = new ListNode(i);
            ListNode list2 = new ListNode(i + 1);
            
            ListNode merged = solution.mergeTwoLists(list1, list2);
            if (merged.val == i && merged.next.val == (i + 1) && merged.next.next == null) passed++;
            total++;
        }
        
        System.out.println("=== Merge Two Sorted Lists Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo example
        System.out.println("\n=== Demo Example ===");
        ListNode demo1 = new ListNode(1);
        demo1.next = new ListNode(2);
        demo1.next.next = new ListNode(4);
        
        ListNode demo2 = new ListNode(1);
        demo2.next = new ListNode(3);
        demo2.next.next = new ListNode(4);
        
        System.out.print("Input: list1=[1,2,4], list2=[1,3,4] -> Output: [");
        ListNode demoResult = solution.mergeTwoLists(demo1, demo2);
        ListNode temp = demoResult;
        while (temp != null) {
            System.out.print(temp.val);
            if (temp.next != null) System.out.print(",");
            temp = temp.next;
        }
        System.out.println("]");
    }
}