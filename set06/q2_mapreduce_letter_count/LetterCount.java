import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LetterCount {
    public static void main(String[] args) throws Exception {
        String letter = args.length > 0 ? args[0].toLowerCase() : "d";
        List<String> mapped = new ArrayList<>();
        for (String line : Files.readAllLines(Paths.get("input/large.txt"))) {
            for (String word : line.toLowerCase().split("\\s+")) {
                if (word.startsWith(letter)) mapped.add(word);
            }
        }
        System.out.println("Letter: " + letter);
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
