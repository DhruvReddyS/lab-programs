# Set 2: MapReduce word count over many text files

**Aim:** Mapper emits (word, 1) for every word; reducer adds the 1s for each word. Input files are in input/.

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

1. Method 1 (simple, works on any Ubuntu, no Hadoop needed)

```bash
cat input/*.txt | python3 mapper.py | sort | python3 reducer.py
```

2. Method 2 (if Hadoop is installed): compile the Java version

```bash
javac -cp $(hadoop classpath) WordCount.java
jar cf wc.jar WordCount*.class
```

3. Copy input to HDFS and run

```bash
hdfs dfs -mkdir -p /wc_input
hdfs dfs -put input/* /wc_input
hadoop jar wc.jar WordCount /wc_input /wc_output
hdfs dfs -cat /wc_output/part-r-00000
```

4. (Hadoop in local mode, no HDFS) works too

```bash
hadoop jar wc.jar WordCount input output
cat output/part-r-00000
```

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
