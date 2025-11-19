package huffman;

import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanDecompressor {

    private Node buildTree(Map<Character, Integer> freqMap) {
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> e : freqMap.entrySet()) {
            pq.add(new Node(e.getKey(), e.getValue()));
        }

        while (pq.size() > 1) {
            Node a = pq.poll();
            Node b = pq.poll();
            pq.add(new Node(a, b));
        }

        return pq.poll();
    }

    public String decompress(String encoded, Map<Character, Integer> freqMap) {
        Node root = buildTree(freqMap);
        StringBuilder output = new StringBuilder();

        Node curr = root;
        for (char bit : encoded.toCharArray()) {
            curr = (bit == '0') ? curr.left : curr.right;

            if (curr.left == null && curr.right == null) {
                output.append(curr.ch);
                curr = root;
            }
        }

        return output.toString();
    }
}