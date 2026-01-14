public class BTS_logic {
    treenode root;

    // Insert operation
    public void insert(int val) {
        root = insertRecursive(root, val);
    }

    private treenode insertRecursive(treenode current, int val) {
        if (current == null) {
            return new treenode(val);
        }
        if (val < current.dataValue) {
            current.leftChild = insertRecursive(current.leftChild, val);
        } else if (val > current.dataValue) {
            current.rightChild = insertRecursive(current.rightChild, val);
        }
        return current;
    }

    // Traversals
    public void inorder(treenode node) {
        if (node != null) {
            inorder(node.leftChild);
            System.out.print(node.dataValue + " ");
            inorder(node.rightChild);
        }
    }

    public void preorder(treenode node) {
        if (node != null) {
            System.out.print(node.dataValue + " ");
            preorder(node.leftChild);
            preorder(node.rightChild);
        }
    }

    public void postorder(treenode node) {
        if (node != null) {
            postorder(node.leftChild);
            postorder(node.rightChild);
            System.out.print(node.dataValue + " ");
        }
    }

    // Search
    public boolean search(treenode node, int key) {
        if (node == null) return false;
        if (node.dataValue == key) return true;
        return key < node.dataValue ? search(node.leftChild, key) : search(node.rightChild, key);
    }

    // Min/Max and Stats
    public int findMin(treenode node) {
        return (node.leftChild == null) ? node.dataValue : findMin(node.leftChild);
    }

    public int findMax(treenode node) {
        return (node.rightChild == null) ? node.dataValue : findMax(node.rightChild);
    }

    public int countLeafNodes(treenode node) {
        if (node == null) return 0;
        if (node.leftChild == null && node.rightChild == null) return 1;
        return countLeafNodes(node.leftChild) + countLeafNodes(node.rightChild);
    }

    public int getHeight(treenode node) {
        if (node == null) return -1;
        return 1 + Math.max(getHeight(node.leftChild), getHeight(node.rightChild));
    }
}