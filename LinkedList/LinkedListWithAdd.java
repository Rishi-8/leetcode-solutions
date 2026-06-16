class Node{
    int value;
    Node next;

    Node(int value){
        this.value = value;
        this.next = null;
    }
}

class LinkedList{
    private Node head;

    void printLinkedList(){
        if(this.head == null) {
            System.out.println("empty linkedList");
        }
        else{
            Node currNode = this.head;
            while(currNode.next != null){
                System.out.print(currNode.value + " -> ");
                currNode = currNode.next;
            }
            System.out.print(currNode.value);
        }
    }

    void add(int value){
        Node newNode = new Node(value);
        if(this.head == null){
            this.head = newNode;
        }
        else{
            Node curr = this.head;
            while(curr.next != null){
                curr = curr.next;
            }
            curr.next = newNode;
        }
    }

    void reverse(){
        if(this.head == null){
            System.out.println("Empty Linked list");
        }
        else{
            Node curr = this.head;
            Node prev = null;
            Node next = null;

            while(curr != null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            this.head = prev;
            System.out.println("List reversed.");
        }
    }
}

class LinkedListWithAdd{
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add(90);
        list.add(40);
        list.add(0);

        list.printLinkedList();
        list.reverse();
        list.printLinkedList();
    }
}