class BinarySearch{
    String binarySearch(int[] list, int target){
        int first = 0;
        int last = list.length;

        while(first <= last){
            int midpoint = Math.floor((first + last)/2);

            if(list[midpoint] == target){
                return "The index of target is at " + midpoint;
            }
            else if(list[midpoint] < target){
                first = midpoint + 1;
            }
            else {
                last = midpoint - 1;
            }
        
            return "target is not in the list";
        }
    }
}

class Loader{
    public static void main(String[] args) {
        int[] alist = {1,2,3,4,5,7,8,9};

        BinarySearch BS = new BinarySearch();
        System.out.println(BS.binarySearch(alist, 3));
    }
}