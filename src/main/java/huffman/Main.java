package huffman;

import java.util.Map;

public class Main {

    public static void main(String[] args) {
        String text = "Hello World";

        HuffmanCompressor compressor = new HuffmanCompressor();
        FrequencyTable ft = compressor.buildFrequencyTable(text);
        String compressed = compressor.compress(text, ft.getMap());

        System.out.println("Original: " + text);
        System.out.println("Compressed: " + compressed);
        System.out.println("Code Table:");
        for (Map.Entry<Character, String> e : compressor.getCodeMap().entrySet()) {
            System.out.println("'" + e.getKey() + "' -> " + e.getValue());
        }

        HuffmanDecompressor decompressor = new HuffmanDecompressor();
        String decompressed = decompressor.decompress(compressed, ft.getMap());

        System.out.println("\nDecompressed: " + decompressed);
    }
}