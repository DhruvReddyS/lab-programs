import java.io.*;
import java.nio.file.*;
import java.util.*;

public class WordCount {
    public static void main(String[] args) throws Exception {
        List<String> mapped = new ArrayList<>();
        for (File f : new File("input").listFiles()) {
            for (String line : Files.readAllLines(f.toPath())) {
                for (String word : line.toLowerCase().split("\\s+")) {
                    if (!word.isEmpty()) mapped.add(word);
                }
            }
        }
        System.out.println("Map phase: " + mapped.size() + " (word, 1) pairs");

        TreeMap<String, Integer> counts = new TreeMap<>();
        for (String word : mapped) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        System.out.println("Reduce phase: " + counts.size() + " unique words\n");

        for (String word : counts.keySet()) {
            System.out.println(word + "\t" + counts.get(word));
        }
    }
}
