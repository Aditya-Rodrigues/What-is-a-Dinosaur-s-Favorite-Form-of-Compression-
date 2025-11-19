package huffman;

import java.util.*;

public class HuffmanCompressor {

    private Map<Character, String> codeMap;

    public HuffmanCompressor() {
        codeMap = new HashMap<>();
    }

    public Map<Character, String> getCodeMap() {
        return codeMap;
    }

    public FrequencyTable buildFrequencyTable(String text) {
        FrequencyTable ft = new FrequencyTable();
        for (char c : text.toCharArray()) {
            ft.add(c);
        }
        return ft;
    }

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

    private void buildCodes(Node node, String code) {
        if (node == null) return;

        if (node.left == null && node.right == null) {
            codeMap.put(node.ch, code);
            return;
        }

        buildCodes(node.left, code + "0");
        buildCodes(node.right, code + "1");
    }

    public String compress(String text, Map<Character, Integer> freqMap) {
        Node root = buildTree(freqMap);
        buildCodes(root, "");

        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(codeMap.get(c));
        }
        return sb.toString();
    }
}