class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        Deque<TreeNode> queue2 = new ArrayDeque<>();

        if (root1 != null) queue.push(root1);
        if (root2 != null) queue2.push(root2);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.pop();
            if (curr.left == null && curr.right == null) {
                list.add(curr.val);
            }

            if (curr.right != null) {
                queue.push(curr.right);
            }
            if (curr.left != null) {
                queue.push(curr.left);
            }
        }

        while (!queue2.isEmpty()) {
            TreeNode curr = queue2.pop();
            if (curr.left == null && curr.right == null) {
                list2.add(curr.val);
            }

            if (curr.right != null) {
                queue2.push(curr.right);
            }
            if (curr.left != null) {
                queue2.push(curr.left);
            }
        }

        return list.equals(list2);
    }
}