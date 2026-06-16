class Node{
    int value;
    Node next;

    //constructor
    Node(int value){
        this.value = value;
        this.next = null;
    }
}

class LinkedList{
    private Node head;

    void add(value){
        Node newNode = new Node(value);
        if(head == null) {
            head = newNode;
        }
        else{
            Node currNode = this.head;
            while(currNode.next){
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }
    }

    String printList() {
        if(!this.head) return null;
        Node currNode = his.head;
        String result = " ";
        while(currNode){

        }
    }
}