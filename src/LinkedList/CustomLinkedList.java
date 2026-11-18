package LinkedList;

public class CustomLinkedList {
    private Node head;
    private Node tail;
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

    public void display() {
        Node tempNode = head;
        while (tempNode.next != null) {
            System.out.print(tempNode.value + "->");
            tempNode = tempNode.next;
        }
        System.out.print(tempNode.value + " End");
    }

    private class Node {
        int value;
        Node next;

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

        public Node(int value) {
            this.value = value;
        }


    }
}
