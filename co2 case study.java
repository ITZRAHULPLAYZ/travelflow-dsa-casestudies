
import java.util.*;

class BPlusNode {
    boolean isLeaf;
    List<Integer> keys;
    List<BPlusNode> children;
    BPlusNode next;

    BPlusNode(boolean isLeaf) {
        this.isLeaf = isLeaf;
        this.keys = new ArrayList<>();
        this.children = new ArrayList<>();
        this.next = null;
    }
}

class BPlusTree {
    private static final int ORDER = 3;
    private BPlusNode root;

    BPlusTree() { root = new BPlusNode(true); }

    public void insert(int key) {
        BPlusNode r = root;
        if (r.keys.size() == 2 * (ORDER - 1)) {
            BPlusNode newRoot = new BPlusNode(false);
            newRoot.children.add(root);
            splitChild(newRoot, 0);
            root = newRoot;
        }
        insertNonFull(root, key);
    }

    private void insertNonFull(BPlusNode node, int key) {
        if (node.isLeaf) {
            int i = Collections.binarySearch(node.keys, key);
            if (i < 0) i = -(i + 1);
            node.keys.add(i, key);
        } else {
            int i = node.keys.size() - 1;
            while (i >= 0 && key < node.keys.get(i)) i--;
            i++;
            BPlusNode child = node.children.get(i);
            if (child.keys.size() == 2 * (ORDER - 1)) {
                splitChild(node, i);
                if (key > node.keys.get(i)) i++;
            }
            insertNonFull(node.children.get(i), key);
        }
    }

    private void splitChild(BPlusNode parent, int i) {
        BPlusNode fullChild = parent.children.get(i);
        BPlusNode newChild = new BPlusNode(fullChild.isLeaf);
        int mid = ORDER - 1;
        int midKey = fullChild.keys.get(mid);

        if (fullChild.isLeaf) {
            newChild.keys.addAll(fullChild.keys.subList(mid, fullChild.keys.size()));
            fullChild.keys.subList(mid, fullChild.keys.size()).clear();
            newChild.next = fullChild.next;
            fullChild.next = newChild;
            parent.keys.add(i, midKey);
        } else {
            newChild.keys.addAll(fullChild.keys.subList(mid + 1, fullChild.keys.size()));
            fullChild.keys.subList(mid, fullChild.keys.size()).clear();
            newChild.children.addAll(fullChild.children.subList(mid + 1, fullChild.children.size()));
            fullChild.children.subList(mid + 1, fullChild.children.size()).clear();
            parent.keys.add(i, midKey);
        }
        parent.children.add(i + 1, newChild);
    }

    public List<Integer> rangeSearch(int low, int high) {
        List<Integer> result = new ArrayList<>();
        BPlusNode leaf = findFirstLeaf(root, low);
        while (leaf != null) {
            for (int key : leaf.keys) {
                if (key >= low && key <= high) result.add(key);
                else if (key > high) return result;
            }
            leaf = leaf.next;
        }
        return result;
    }

    private BPlusNode findFirstLeaf(BPlusNode node, int key) {
        if (node.isLeaf) return node;
        int i = 0;
        while (i < node.keys.size() && key >= node.keys.get(i)) i++;
        return findFirstLeaf(node.children.get(i), key);
    }

    public void printLeafChain() {
        BPlusNode leaf = root;
        while (!leaf.isLeaf) leaf = leaf.children.get(0);
        System.out.print("Leaf Chain (all prices): ");
        while (leaf != null) {
            System.out.print(leaf.keys + " -> ");
            leaf = leaf.next;
        }
        System.out.println("null");
    }
}

public class TravelFlowBPlusTree {
    public static void main(String[] args) {
        BPlusTree tree = new BPlusTree();
        int[] prices = {4500, 12000, 7800, 3200, 9500, 15000, 6200, 11000, 2800, 8400};

        System.out.println("=== TravelFlow - Booking Price Index (B+ Tree) ===");
        System.out.println("\nInserting flight prices (INR):");
        for (int p : prices) {
            System.out.println("  Inserting: " + p);
            tree.insert(p);
        }

        System.out.println("\n--- B+ Tree Leaf Chain ---");
        tree.printLeafChain();

        System.out.println("\n--- Range Query: Flights between INR 5000 - 10000 ---");
        System.out.println("Results: " + tree.rangeSearch(5000, 10000));

        System.out.println("\n--- Range Query: Budget flights under INR 5000 ---");
        System.out.println("Results: " + tree.rangeSearch(0, 5000));

        System.out.println("\n--- Range Query: Premium flights above INR 10000 ---");
        System.out.println("Results: " + tree.rangeSearch(10000, 20000));

        System.out.println("\nTime Complexity:");
        System.out.println("  Insert: O(log n)");
        System.out.println("  Range Search: O(log n + k) where k = result count");
        System.out.println("Space Complexity: O(n)");
    }
}