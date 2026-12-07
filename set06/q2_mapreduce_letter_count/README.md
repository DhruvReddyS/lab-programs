# Set 6: MapReduce: count only words starting with a given letter

**Aim:** Map phase: emit (word, 1) only for words that start with the given letter. Reduce phase: add up the counts for each word. input/large.txt has 5000 lines.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set06/q2_mapreduce_letter_count` downloads every file for this program.

## Code

### LetterCount.java
```java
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
```

### HadoopLetterCount.java
```java
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class HadoopLetterCount {

    public static class Map extends Mapper<Object, Text, Text, IntWritable> {
        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            String letter = context.getConfiguration().get("letter");
            for (String word : value.toString().toLowerCase().split("\\s+")) {
                if (word.startsWith(letter)) context.write(new Text(word), new IntWritable(1));
            }
        }
    }

    public static class Reduce extends Reducer<Text, IntWritable, Text, IntWritable> {
        public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
            int sum = 0;
            for (IntWritable v : values) sum += v.get();
            context.write(key, new IntWritable(sum));
        }
    }

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        conf.set("letter", args[2]);
        Job job = Job.getInstance(conf, "letter word count");
        job.setJarByClass(HadoopLetterCount.class);
        job.setMapperClass(Map.class);
        job.setReducerClass(Reduce.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T) and install Java (only once per computer; skip if java -version already works)

```bash
sudo apt update
sudo apt install -y default-jdk
java -version
```

2. Make a folder for this program and go into it

```bash
mkdir set06_q2
cd set06_q2
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi LetterCount.java
```

4. Get the input file (5000 lines, so download it instead of typing)

```bash
mkdir input
wget -O input/large.txt https://raw.githubusercontent.com/DhruvReddyS/lab-programs/main/set06/q2_mapreduce_letter_count/input/large.txt
```

5. Method 1 (plain Java, works on any Ubuntu): compile and run with the letter d

```bash
javac LetterCount.java
java LetterCount d
```

6. Any other letter, e.g. c

```bash
java LetterCount c
```

7. Method 2 (only if Hadoop is installed): save HadoopLetterCount.java, compile, run

```bash
vi HadoopLetterCount.java
javac -cp $(hadoop classpath) HadoopLetterCount.java
jar cf lc.jar HadoopLetterCount*.class
hadoop jar lc.jar HadoopLetterCount input output d
cat output/part-r-00000
```

## Output
```text
===== java LetterCount d =====
Letter: d
Map phase: 13744 (word, 1) pairs
Reduce phase: 9 unique words

data	1568
database	1564
deploy	1524
design	1499
disk	1488
distributed	1527
docker	1500
domain	1562
driver	1512

===== java LetterCount c =====
Letter: c
Map phase: 7561 (word, 1) pairs
Reduce phase: 5 unique words

client	1555
cloud	1479
cluster	1496
compute	1480
cpu	1551

===== Method 2: hadoop jar lc.jar HadoopLetterCount input output d ; cat output/part-r-00000 =====
INFO mapreduce.Job: Job ... completed successfully
(same counts as letter d above)
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **NullPointerException / NoSuchFileException**: The input folder is missing. Run the program from the folder that contains input/.
- **hadoop: command not found**: Hadoop is not installed. Use Method 1 (plain Java); it gives the same result.
