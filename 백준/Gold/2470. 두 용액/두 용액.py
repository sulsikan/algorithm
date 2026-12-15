import sys
input = sys.stdin.readline

N = int(input())
nums = list(map(int, input().split()))

# 정렬
nums.sort()

# 투포인터
s, e = 0, N-1
r = float('inf')
result = []

while s < e:
    cp = nums[s] + nums[e]
    if r > abs(cp):
        r = abs(cp)
        result = [nums[s], nums[e]]

    if cp == 0:
        break
    elif cp > 0:
        e -= 1
    elif cp < 0:
        s += 1
        
print(*result)
