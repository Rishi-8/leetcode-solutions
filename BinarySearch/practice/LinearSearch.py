def linear_search(list, target):
    for i in range(0, len(list)):
        if list[i] == target:
            return "The index of "+ str(target) + " is " + str(i)
        
    return "Target doesn't exist in list"

numbs = [1,2,3,4,5,6,7,8,9,10]

result = linear_search(numbs, 2)

print(result)