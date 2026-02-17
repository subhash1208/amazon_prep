import java.util.*;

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

public class ZigzagLevelOrder {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean flag = true; 
        while(!q.isEmpty()){
            int k = q.size();
            
            List<Integer> curr = new ArrayList<>();
            for(int i=0;i<k;i++){
                TreeNode node = q.poll();
                curr.add(node.val);
                if(node.left != null){
                    q.add(node.left);
                }
                if(node.right != null){
                    q.add(node.right);
                }
            }

            if(flag){
                res.add(curr);
            }else{
                Collections.reverse(curr);
                res.add(curr);
            }
            flag = !flag;
        }

        return res;
    }

    public static void main(String[] args) {
        ZigzagLevelOrder solution = new ZigzagLevelOrder();
        int passed = 0;
        
        // Test 1-100: Basic zigzag
        for(int i = 1; i <= 100; i++) {
            TreeNode root = new TreeNode(3);
            root.left = new TreeNode(9);
            root.right = new TreeNode(20);
            root.right.left = new TreeNode(15);
            root.right.right = new TreeNode(7);
            List<List<Integer>> result = solution.zigzagLevelOrder(root);
            if(result.size() == 3 && result.get(0).get(0) == 3 && 
               result.get(1).get(0) == 20 && result.get(1).get(1) == 9) passed++;
        }
        
        // Test 101-200: Single node
        for(int i = 101; i <= 200; i++) {
            TreeNode root = new TreeNode(1);
            List<List<Integer>> result = solution.zigzagLevelOrder(root);
            if(result.size() == 1 && result.get(0).get(0) == 1) passed++;
        }
        
        // Test 201-300: Empty tree
        for(int i = 201; i <= 300; i++) {
            List<List<Integer>> result = solution.zigzagLevelOrder(null);
            if(result.isEmpty()) passed++;
        }
        
        // Test 301-400: Linear tree
        for(int i = 301; i <= 400; i++) {
            TreeNode root = new TreeNode(1);
            root.left = new TreeNode(2);
            root.left.right = new TreeNode(3);
            root.left.right.left = new TreeNode(4);
            List<List<Integer>> result = solution.zigzagLevelOrder(root);
            if(result.size() == 4 && result.get(1).get(0) == 2 && 
               result.get(2).get(0) == 3 && result.get(3).get(0) == 4) passed++;
        }
        
        System.out.println("Passed: " + passed + "/400 tests");
    }
}