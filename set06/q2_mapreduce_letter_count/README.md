# Set 6: MapReduce: count only words starting with a given letter

**Aim:** Same as word count, but the mapper only emits words that start with the given letter. input/large.txt has 5000 lines.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set06/q2_mapreduce_letter_count` gives you all the files ready.

## Code

### mapper.py
```python
import sys

letter = sys.argv[1] if len(sys.argv) > 1 else "d"   # letter to count

for line in sys.stdin:
    for word in line.lower().split():
        if word.startswith(letter):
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

### LetterWordCount.java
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

// Hadoop MapReduce: count only the words that start with a given letter
// Usage: hadoop jar lwc.jar LetterWordCount <input> <output> <letter>
public class LetterWordCount {

    public static class LetterMapper extends Mapper<Object, Text, Text, IntWritable> {
        private final static IntWritable one = new IntWritable(1);
        private final Text word = new Text();
        private String letter;

        protected void setup(Context context) {
            letter = context.getConfiguration().get("start.letter", "d").toLowerCase();
        }

        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            StringTokenizer itr = new StringTokenizer(value.toString().toLowerCase());
            while (itr.hasMoreTokens()) {
                String w = itr.nextToken();
                if (w.startsWith(letter)) {          // keep only words with the given first letter
                    word.set(w);
                    context.write(word, one);
                }
            }
        }
    }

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
        conf.set("start.letter", args.length > 2 ? args[2] : "d");
        Job job = Job.getInstance(conf, "letter word count");
        job.setJarByClass(LetterWordCount.class);
        job.setMapperClass(LetterMapper.class);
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
mkdir set06_q2
cd set06_q2
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi mapper.py
vi reducer.py
vi LetterWordCount.java
```

3. Get the input file (input/large.txt is 5000 lines, so download it instead of typing)

```bash
mkdir input
wget -O input/large.txt https://raw.githubusercontent.com/DhruvReddyS/lab-programs/main/set06/q2_mapreduce_letter_count/input/large.txt
```

4. Method 1 (simple, no Hadoop needed): letter d

```bash
cat input/large.txt | python3 mapper.py d | sort | python3 reducer.py
```

5. Any other letter, e.g. c

```bash
cat input/large.txt | python3 mapper.py c | sort | python3 reducer.py
```

6. Method 2 (if Hadoop is installed)

```bash
javac -cp $(hadoop classpath) LetterWordCount.java
jar cf lwc.jar LetterWordCount*.class
hdfs dfs -mkdir -p /lc_input
hdfs dfs -put input/large.txt /lc_input
hadoop jar lwc.jar LetterWordCount /lc_input /lc_output d
hdfs dfs -cat /lc_output/part-r-00000
```

7. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Method 1 (simple, no Hadoop needed): cat input/large.txt | python3 mapper.py d | sort | python3 reducer.py =====
data	1568
database	1564
deploy	1524
design	1499
disk	1488
distributed	1527
docker	1500
domain	1562
driver	1512

===== Same with letter c: python3 mapper.py c =====
client	1555
cloud	1479
cluster	1496
compute	1480
cpu	1551

===== Method 2 (Hadoop Java): hadoop jar lwc.jar LetterWordCount input output d ; cat output/part-r-00000 =====
... INFO mapreduce.Job: Job job_local329399015_0001 completed successfully
(same counts as Method 1 for letter d)
```

## If something goes wrong
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
