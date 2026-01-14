public class MainM {
    public static void main(String[] args) {
        // This line fixes the "red text" errors from your screenshot!
        BTS_logic tree = new BTS_logic();

        int[] elements = {50, 30, 70, 20, 40, 60, 80};

        for (int x : elements) {
            tree.insert(x);
        }

        System.out.println("BST Operations:");
        System.out.print("Inorder:   "); tree.inorder(tree.root);
        System.out.print("\nPreorder:  "); tree.preorder(tree.root);
        System.out.print("\nPostorder: "); tree.postorder(tree.root);

        System.out.println("\n\nSearch 60: " + (tree.search(tree.root, 60) ? "Found" : "Not Found"));
        System.out.println("Min Value: " + tree.findMin(tree.root));
        System.out.println("Max Value: " + tree.findMax(tree.root));
        System.out.println("Leaf Nodes: " + tree.countLeafNodes(tree.root));
        System.out.println("Tree Height: " + tree.getHeight(tree.root));
    }
}