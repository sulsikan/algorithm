import sys
input = sys.stdin.readline

N, M = map(int, input().split())
nohear = set()
nosee = set()

for i in range(N):
    nohear.add(input().rstrip())

for i in range(M):
    nosee.add(input().rstrip())

print(len(nohear & nosee))
for n in sorted(nohear & nosee):
    print(n)