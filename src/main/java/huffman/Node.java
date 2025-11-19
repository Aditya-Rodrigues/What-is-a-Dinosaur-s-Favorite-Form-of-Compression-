package huffman;

public class Node implements Comparable<Node> {
    public char ch;
    public int freq;
    public Node left;
    public Node right;

    public Node(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
        this.left = null;
        this.right = null;
    }

    public Node(Node left, Node right) {
        this.ch = '\0';
        this.freq = left.freq + right.freq;
        this.left = left;
        this.right = right;
    }

    @Override
    public int compareTo(Node o) {
        return this.freq - o.freq;
    }
}