class Solution {
    int diameter = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {

        if(root == null) return 0;

        depth(root);

        return diameter;

    }

    public int depth(TreeNode root){

        if(root == null) return 0;

        int left = depth(root.left);
        int right = depth(root.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);

    }
}