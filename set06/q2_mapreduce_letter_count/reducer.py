import sys

counts = {}
for line in sys.stdin:
    word, count = line.split("\t")
    counts[word] = counts.get(word, 0) + int(count)

for word in sorted(counts):
    print(word, counts[word], sep="\t")
