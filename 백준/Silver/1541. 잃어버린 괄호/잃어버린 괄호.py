import sys
input = sys.stdin.readline

calc = str(input())
split_minus = calc.split('-')

nums = []
result = 0

for num in split_minus:
    split_plus = num.split('+')
    split_plus = map(int, split_plus)
    nums.append(sum(split_plus))

for i in range(len(nums)):
    if i == 0:
        result += nums[i]
    else:
        result -= nums[i]

print(result)