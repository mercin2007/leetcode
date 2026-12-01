class Solution {
    public int rob(TreeNode root) {
        int[] result = robSub(root);
        return Math.max(result[0], result[1]);
    }

    private int[] robSub(TreeNode node) {
        if (node == null) return new int[2];

        int[] left = robSub(node.left);
        int[] right = robSub(node.right);

        int[] res = new int[2];
        // Choice 0: Skip current node -> take max of robbing or skipping each child
        res[0] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        
        // Choice 1: Rob current node -> cannot rob either child
        res[1] = node.val + left[0] + right[0];

        return res;
    }
}