import sys
input = sys.stdin.readline

# N, M은 500,000 이하의 자연수
N, M = map(int, input().split())

nohear = set()
result = []

for i in range(N):
    nohear.add(input().rstrip())
for i in range(M):
    name = input().rstrip()
    if name in nohear:
        result.append(name)

result.sort()
print(len(result))
for name in result:
    print(name)