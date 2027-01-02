/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if (root == null) {
            return null;
        }
        
        // Start with the leftmost node of the current level
        Node leftmost = root;
        
        // Since it's a perfect binary tree, if leftmost.left exists, there is a next level
        while (leftmost.left != null) {
            Node head = leftmost;
            
            // Iterate across the current level using the already-established next pointers
            while (head != null) {
                // Connection 1: left child -> right child (same parent)
                head.left.next = head.right;
                
                // Connection 2: right child -> next node's left child (different parents)
                if (head.next != null) {
                    head.right.next = head.next.left;
                }
                
                // Move to the next node on the current level
                head = head.next;
            }
            
            // Move down to the next level
            leftmost = leftmost.left;
        }
        
        return root;
    }
}