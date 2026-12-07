package LinkedList;

public class CustomLinkedList {
    private Node head;
    private Node tail;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    private int size;

    public CustomLinkedList() {
        this.size = 0;
    }


    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        this.head = node;

        if (tail == null) {
            tail = head;
        }
        this.size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (tail == null) {
            addFirst(value);
            return;
        }
        tail.next = node;
        tail = node;
        if (head == null) {
            head = tail;
        }
        this.size++;
    }

    public void insert(int index, int value) {
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }
        Node temp = head;// getting head value as temp since only thing we are having input it will have the link chain
        for (int i = 1; i < index; i++) {
            temp=head.next; // finding the node of index-1
        }
        Node node = new Node(value,temp.next);
        temp.next=node;
        size++;
    }

    public int deleteFirst() {
        Node temp = head;
        head = temp.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return temp.value;
    }

    // 1-->2-->3-->4-->5  ========> 1 2 3 4

    public int  deleteLast(){
        Node node = find(size - 2);
        int value =node.next.value;
        node.next= node.next.next;
        size--;
        return value;
    }
    // 1-->2-->3-->4-->5  ========> 1 2  4 5
    public int delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }

        Node temp =head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        int value=temp.next.value;
        temp.next=temp.next.next;
        return value;
    }

    public Node find(int index) {
        if (index == 0) {
            return head;
        }
        if (index == size) {
            return tail;
        }
        Node temp = head.next;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public void display() {
        Node tempNode = head;
        while (tempNode!= null) {
            System.out.print(tempNode.value + "->");
            tempNode = tempNode.next;
        }
        System.out.println("END");
    }

    public class Node {
        int value;
        Node next;

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

        public Node(int value) {
            this.value = value;
        }

        public void insertRec(int value, int index){
            head= insertRec(value,index,head);
            size++;
        }

        public Node insertRec(int value, int index, Node node){
            if(index==0){
                Node tempNode =new Node(value);
                tempNode.next=node;
                return tempNode;
            }
            node.next= insertRec(value,index-1,node.next);
            return node;
        }


        public Node insertRecRev(int value, int index, Node node){
            if(index==0) {
                Node tempNode = new Node(value);
                tempNode.next = node;
                return tempNode;
            }

            node.next=insertRecRev(value,index,node);

        }
    }
}
