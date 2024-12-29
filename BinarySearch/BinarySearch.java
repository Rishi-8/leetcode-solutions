class BinarySearch {
    int binarySearch(int[] array, int target){
        int first = 0;
        int last = array.length - 1;

        while(first<=last){
            int mid = (first + last)/2;
            if(array[mid] == target){
                return mid;
            }
            else{
                if(array[mid]<target){
                    first=mid+1;
                }
                else{
                    last=mid-1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args){
        int[] alist = {1,3,4,5,7,9,12,15,20};
        BinarySearch bs = new BinarySearch();
        int result = bs.binarySearch(alist, 9);
        System.out.println(result);
    }
}