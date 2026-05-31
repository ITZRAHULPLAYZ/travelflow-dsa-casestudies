
class AVLNode {
    String destination;
    int height;
    AVLNode left, right;

    AVLNode(String dest) {
        destination = dest;
        height = 1;
    }
}

class AVLTree {
    private AVLNode root;

    private int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    private int balanceFactor(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private void updateHeight(AVLNode node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left, T2 = x.right;
        x.right = y; y.left = T2;
        updateHeight(y); updateHeight(x);
        System.out.println("  [RR Rotation at: " + y.destination + "]");
        return x;
    }

    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right, T2 = y.left;
        y.left = x; x.right = T2;
        updateHeight(x); updateHeight(y);
        System.out.println("  [LL Rotation at: " + x.destination + "]");
        return y;
    }

    private AVLNode balance(AVLNode node, String dest) {
        updateHeight(node);
        int bf = balanceFactor(node);
        if (bf > 1 && dest.compareTo(node.left.destination) < 0)
            return rotateRight(node);
        if (bf < -1 && dest.compareTo(node.right.destination) > 0)
            return rotateLeft(node);
        if (bf > 1 && dest.compareTo(node.left.destination) > 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bf < -1 && dest.compareTo(node.right.destination) < 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    public void insert(String dest) { root = insertRec(root, dest); }

    private AVLNode insertRec(AVLNode node, String dest) {
        if (node == null) return new AVLNode(dest);
        if (dest.compareTo(node.destination) < 0)
            node.left = insertRec(node.left, dest);
        else if (dest.compareTo(node.destination) > 0)
            node.right = insertRec(node.right, dest);
        else return node;
        return balance(node, dest);
    }

    public boolean search(String dest) {
        AVLNode curr = root;
        while (curr != null) {
            int cmp = dest.compareTo(curr.destination);
            if (cmp == 0) return true;
            curr = cmp < 0 ? curr.left : curr.right;
        }
        return false;
    }

    private AVLNode minNode(AVLNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public void delete(String dest) { root = deleteRec(root, dest); }

    private AVLNode deleteRec(AVLNode node, String dest) {
        if (node == null) return null;
        if (dest.compareTo(node.destination) < 0)
            node.left = deleteRec(node.left, dest);
        else if (dest.compareTo(node.destination) > 0)
            node.right = deleteRec(node.right, dest);
        else {
            if (node.left == null || node.right == null)
                return node.left != null ? node.left : node.right;
            AVLNode successor = minNode(node.right);
            node.destination = successor.destination;
            node.right = deleteRec(node.right, successor.destination);
        }
        return balance(node, node.destination);
    }

    public void inorder() {
        System.out.print("Destinations (sorted): ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(AVLNode node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.destination + " ");
        inorderRec(node.right);
    }
}

public class TravelFlowAVL {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        String[] destinations = {
            "Paris", "Tokyo", "Dubai", "London", "Bali",
            "NewYork", "Singapore", "Sydney", "Rome", "Bangkok"
        };

        System.out.println("=== TravelFlow - Destination Index (AVL Tree) ===");
        System.out.println("\nInserting destinations:");
        for (String dest : destinations) {
            System.out.println("Inserting: " + dest);
            tree.insert(dest);
        }

        System.out.println("\n--- Inorder Traversal ---");
        tree.inorder();

        System.out.println("\n--- Search Operations ---");
        String[] queries = {"Dubai", "Maldives", "Tokyo", "Cairo"};
        for (String q : queries) {
            System.out.println("Search '" + q + "': " + (tree.search(q) ? "FOUND" : "NOT FOUND"));
        }

        System.out.println("\n--- Deletion ---");
        System.out.println("Deleting: Bali");
        tree.delete("Bali");
        System.out.println("After deletion:");
        tree.inorder();

        System.out.println("\nTime Complexity: Insert/Delete/Search = O(log n)");
        System.out.println("Space Complexity: O(n)");
    }
}