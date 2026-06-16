class LinkedListWithFindMiddle{
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.add(12);
        list.add(13);
        list.add(14);
        list.add(17);
        list.remove();
        System.out.println(list.search(13));
        System.out.println(list.findMiddle());
        
        list.printList();
    }
}

class Node{
    int value;
    Node next;
    
    Node(int value){
        this.value = value;
        this.next = null;
    }
}

class LinkedList{
    Node head;
    
    void add(int value){
        Node newNode = new Node(value);
        
        if(head == null){
            head = newNode;
        }
        else{
            Node curr = head;
            while(curr.next != null){
                curr = curr.next;
            }
            curr.next = newNode;
        }
    }
    
    void printList(){
        if(head == null){
            System.out.println("list is empty");
        }
        else{
            Node curr = head;
            while(curr != null){
                System.out.print(curr.value + " ");
                curr = curr.next;
            }
        }
    }
    
    void remove(){
        if(head == null){
            System.out.println("list is empty");
        }
        else{
            head = head.next;
        }
    }
    
    int search(int target){
        int index = 0;
        if(head == null){
            return -1;
        }
        else{
            Node curr = head;
            while(curr!=null){
                if(curr.value == target) return index;
                index++;
                curr = curr.next;
            }
        }
        return -1;
    }
    
    int findMiddle(){
        if(head == null){
            return -1;
        }
        else{
            Node slow = head;
            Node fast = head;
            
            while(fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
            
            return slow.value;
        }
    }
}