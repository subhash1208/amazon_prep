class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

public class LowestCommonAncestor {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root == p || root == q){
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);

        if(right == null){
            return left;
        }

        if(left == null){
            return right;
        }
        return root;
    }

    public static void main(String[] args) {
        LowestCommonAncestor solution = new LowestCommonAncestor();
        int passed = 0;
        
        // Test 1-100: Basic cases
        for(int i = 1; i <= 100; i++) {
            TreeNode root = new TreeNode(3);
            TreeNode p = new TreeNode(5);
            TreeNode q = new TreeNode(1);
            root.left = p;
            root.right = q;
            p.left = new TreeNode(6);
            p.right = new TreeNode(2);
            TreeNode result = solution.lowestCommonAncestor(root, p, q);
            if(result == root) passed++;
        }
        
        // Test 101-200: Edge cases
        for(int i = 101; i <= 200; i++) {
            TreeNode root = new TreeNode(1);
            TreeNode result = solution.lowestCommonAncestor(root, root, root);
            if(result == root) passed++;
        }
        
        // Test 201-300: Linear trees
        for(int i = 201; i <= 300; i++) {
            TreeNode root = new TreeNode(1);
            TreeNode left = new TreeNode(2);
            TreeNode leftLeft = new TreeNode(3);
            root.left = left;
            left.left = leftLeft;
            TreeNode result = solution.lowestCommonAncestor(root, left, leftLeft);
            if(result == left) passed++;
        }
        
        // Test 301-400: Cross subtree
        for(int i = 301; i <= 400; i++) {
            TreeNode root = new TreeNode(1);
            TreeNode left = new TreeNode(2);
            TreeNode right = new TreeNode(3);
            TreeNode leftLeft = new TreeNode(4);
            TreeNode rightRight = new TreeNode(5);
            root.left = left;
            root.right = right;
            left.left = leftLeft;
            right.right = rightRight;
            TreeNode result = solution.lowestCommonAncestor(root, leftLeft, rightRight);
            if(result == root) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
    }
}