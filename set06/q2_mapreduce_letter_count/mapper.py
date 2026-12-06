import sys

letter = sys.argv[1] if len(sys.argv) > 1 else "d"   # letter to count

for line in sys.stdin:
    for word in line.lower().split():
        if word.startswith(letter):
            print(word, 1, sep="\t")
