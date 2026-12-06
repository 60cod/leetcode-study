class Solution {
    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {
        int size = 0;
        ListNode node = head;

        while (node != null) {
            size++;
            node = node.next;
        }

        current = head;
        return buildTree(0, size - 1);
    }

    private TreeNode buildTree(int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        TreeNode leftNode = buildTree(left, mid - 1);

        TreeNode root = new TreeNode(current.val);
        current = current.next;

        root.left = leftNode;
        root.right = buildTree(mid + 1, right);

        return root;
    }
}

// 시간 복잡도 - O(n), n은 연결 리스트의 노드 개수
// 공간 복잡도 - O(log n), 재귀 스택 공간