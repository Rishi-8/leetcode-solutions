def linear_search(list, target):
    for i in range(0,len(list)):
        if list[i] == target:
            return "index of the element is " + str(i)
    return "index not found"

alist = [23,45,7,8,1,5,78,90,22]
print(linear_search(alist, 22))