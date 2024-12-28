def recursive_binary_search(list, target):
    if len(list) == 0:
        return None
    
    else:
        midpoint = (len(list))//2

        if list[midpoint] == target:
            return "the target is at index " + str(midpoint)
        
        else:
            if list[midpoint] < target:
                return recursive_binary_search(list[midpoint+1:], target)
            
            else:
                return recursive_binary_search(list[:midpoint], target)

nums = [1,2,3,4,5,6,7,8,9,10]

print(recursive_binary_search(nums,5))
    
