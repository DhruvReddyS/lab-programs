# Set 2: MapReduce word count over many text files

**Aim:** Mapper emits (word, 1) for every word; reducer adds the 1s for each word. Input files are in input/.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set02/q2_mapreduce_wordcount` gives you all the files ready.

## Code

### mapper.py
```python
import sys

for line in sys.stdin:
    for word in line.lower().split():
        print(word, 1, sep="\t")
```

### reducer.py
```python
import sys

counts = {}
for line in sys.stdin:
    word, count = line.split("\t")
    counts[word] = counts.get(word, 0) + int(count)

for word in sorted(counts):
    print(word, counts[word], sep="\t")
```

### WordCount.java
```java
import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

// Hadoop MapReduce word count over every file in the input folder
public class WordCount {

    // Map: (offset, line) -> (word, 1)
    public static class TokenizerMapper extends Mapper<Object, Text, Text, IntWritable> {
        private final static IntWritable one = new IntWritable(1);
        private final Text word = new Text();

        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            StringTokenizer itr = new StringTokenizer(value.toString().toLowerCase());
            while (itr.hasMoreTokens()) {
                word.set(itr.nextToken());
                context.write(word, one);
            }
        }
    }

    // Reduce: (word, [1,1,1...]) -> (word, total)
    public static class IntSumReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
        private final IntWritable result = new IntWritable();

        public void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
            int sum = 0;
            for (IntWritable val : values) {
                sum += val.get();
            }
            result.set(sum);
            context.write(key, result);
        }
    }

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "word count");
        job.setJarByClass(WordCount.class);
        job.setMapperClass(TokenizerMapper.class);
        job.setCombinerClass(IntSumReducer.class);
        job.setReducerClass(IntSumReducer.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set02_q2
cd set02_q2
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi mapper.py
vi reducer.py
vi WordCount.java
```

3. Create the input folder with a few text files (in vi: i, type a few sentences, Esc, :wq)

```bash
mkdir input
vi input/file1.txt
vi input/file2.txt
vi input/file3.txt
```

4. Method 1 (simple, works on any Ubuntu, no Hadoop needed)

```bash
cat input/*.txt | python3 mapper.py | sort | python3 reducer.py
```

5. Method 2 (if Hadoop is installed): compile the Java version

```bash
javac -cp $(hadoop classpath) WordCount.java
jar cf wc.jar WordCount*.class
```

6. Copy input to HDFS and run

```bash
hdfs dfs -mkdir -p /wc_input
hdfs dfs -put input/* /wc_input
hadoop jar wc.jar WordCount /wc_input /wc_output
hdfs dfs -cat /wc_output/part-r-00000
```

7. (Hadoop in local mode, no HDFS) works too

```bash
hadoop jar wc.jar WordCount input output
cat output/part-r-00000
```

8. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Method 1 (simple, no Hadoop needed): cat input/*.txt | python3 mapper.py | sort | python3 reducer.py =====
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

===== Method 2 (Hadoop Java): hadoop jar wc.jar WordCount input output ; cat output/part-r-00000 =====
... INFO mapreduce.Job: Job job_local1042094821_0001 completed successfully
(same counts as Method 1)
```

## If something goes wrong
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
