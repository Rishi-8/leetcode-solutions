class Node{
    int value;
    Node next;

    Node(int value) {
        this.value = value;
        this.next = null;
    }

    //second constructor for option to put next node
    Node(int value, Node next) {
        this.value = value;
        this.next = next;
    }
}

class LinkedList {
    public static Node convertArr2LL(int[] arr){
        Node head = new Node(arr[0]);
        Node curr = head;

        for(int i=1; i<arr.length; i++){
            Node newNode = new Node(arr[i]);
            curr.next = newNode;
            curr = curr.next;
        }

        return head;
    }

    public static void printLinkedList(Node head){
        Node curr = head;

        while(curr!=null){
            System.out.print(curr.value + " ");
            curr = curr.next;
        }
        System.out.println("");
    }

    public static int size(Node head){
        Node curr = head;
        int count = 0;

        while(curr!=null){
            curr = curr.next;
            count++;
        }

        return count;
    }

    public static int checkIfExist(Node head, int value){
        Node curr = head;

        while(curr != null){
            if(curr.value == value) return 1;
            curr = curr.next;
        }
        return 0;
    }
}

class LinkedListConvertArray{
    public static void main(String[] args){
        int[] nums = {12,3,4,5,6,9};
        LinkedList list = new LinkedList();
        Node head = list.convertArr2LL(nums);
        System.out.println(head.value);
        list.printLinkedList(head);
        System.out.println("size of linked list is " + list.size(head));
        System.out.println(list.checkIfExist(head, 2));
    }
}
