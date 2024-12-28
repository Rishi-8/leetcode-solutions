def binary_search(list, target):
    first = 0
    last = len(list)-1
    while first <= last:
        midpoint = first + last//2
        if list[midpoint] == target:
            return "index of target is " + str(midpoint)
        elif list[midpoint] < target:
            first = midpoint + 1
        else:
            last = midpoint - 1
    
    return "target doesn't exist"

alist = [12,34,56,78,79,80,85,87,90,93]
print(binary_search(alist, 34))