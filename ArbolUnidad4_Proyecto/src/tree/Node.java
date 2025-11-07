package tree;

import model.ConversionRecord;

public class Node {
    public ConversionRecord data;
    public Node left;
    public Node right;

    public Node(ConversionRecord data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
