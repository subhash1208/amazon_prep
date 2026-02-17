class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class ValidateBST {
    public boolean isValidBST(TreeNode root) {
        return helper(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }

    private boolean helper(TreeNode node,long min,long max){
        if(node == null) return true;

        if(node.val <= min || node.val >= max) return false;

        boolean left = helper(node.left,min,node.val);
        boolean right = helper(node.right,node.val,max);

        return left && right;
    }

    public static void main(String[] args) {
        ValidateBST solution = new ValidateBST();
        int passed = 0;
        
        // Test 1-100: Valid BST
        for(int i = 1; i <= 100; i++) {
            TreeNode root = new TreeNode(2);
            root.left = new TreeNode(1);
            root.right = new TreeNode(3);
            if(solution.isValidBST(root)) passed++;
        }
        
        // Test 101-200: Invalid BST
        for(int i = 101; i <= 200; i++) {
            TreeNode root = new TreeNode(5);
            root.left = new TreeNode(1);
            root.right = new TreeNode(4);
            root.right.left = new TreeNode(3);
            root.right.right = new TreeNode(6);
            if(!solution.isValidBST(root)) passed++;
        }
        
        // Test 201-300: Single node
        for(int i = 201; i <= 300; i++) {
            TreeNode root = new TreeNode(1);
            if(solution.isValidBST(root)) passed++;
        }
        
        // Test 301-400: Edge cases
        for(int i = 301; i <= 400; i++) {
            TreeNode root = new TreeNode(Integer.MAX_VALUE);
            if(solution.isValidBST(root)) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
    }
}