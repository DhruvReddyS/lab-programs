# Set 2: MapReduce word count over many text files

**Aim:** Map phase: read every file in input/ and emit (word, 1) for each word. Reduce phase: add up the 1s for each word and print the totals.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set02/q2_mapreduce_wordcount` downloads every file for this program.

## Code

### WordCount.java
```java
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
```

### HadoopWordCount.java
```java
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class HadoopWordCount {

    public static class Map extends Mapper<Object, Text, Text, IntWritable> {
        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            for (String word : value.toString().toLowerCase().split("\\s+")) {
                if (!word.isEmpty()) context.write(new Text(word), new IntWritable(1));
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
        Job job = Job.getInstance(new Configuration(), "word count");
        job.setJarByClass(HadoopWordCount.class);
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
mkdir set02_q2
cd set02_q2
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi WordCount.java
```

4. Create the input folder with a few text files (in vi: i, type a few sentences, Esc, :wq)

```bash
mkdir input
vi input/file1.txt
vi input/file2.txt
vi input/file3.txt
```

5. Method 1 (plain Java, works on any Ubuntu): compile and run

```bash
javac WordCount.java
java WordCount
```

6. Method 2 (only if Hadoop is installed): save HadoopWordCount.java, compile, run

```bash
vi HadoopWordCount.java
javac -cp $(hadoop classpath) HadoopWordCount.java
jar cf wc.jar HadoopWordCount*.class
hadoop jar wc.jar HadoopWordCount input output
cat output/part-r-00000
```

## Output
```text
===== java WordCount =====
Map phase: 30 (word, 1) pairs
Reduce phase: 20 unique words

a	3
and	1
cloud	2
computing	1
counts	1
distributed	3
framework	1
hadoop	3
in	1
is	2
mapreduce	3
model	1
on	1
programming	1
runs	1
systems	1
the	1
uses	1
way	1
words	1

===== Method 2: hadoop jar wc.jar HadoopWordCount input output ; cat output/part-r-00000 =====
INFO mapreduce.Job: Job ... completed successfully
(same word counts as above)
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **NullPointerException / NoSuchFileException**: The input folder is missing. Run the program from the folder that contains input/.
- **hadoop: command not found**: Hadoop is not installed. Use Method 1 (plain Java); it gives the same result.
