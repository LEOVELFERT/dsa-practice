package LinkedList;

public class CustomDoublyLinkedList {
    private Node head;

    class Node {
        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    public void addFirst(int value) {
        Node node = new Node(value);
        if (head != null) {
            head.prev = node;
        }
        node.next = head;
        node.prev = null;
        head=node;
    }


    public void display() {
        Node node = head;
        Node lastNode = null;
        while (node != null) {
            System.out.print(node.value + "->");
            lastNode = node;
            node = node.next;
        }
        System.out.println("END");

        while (lastNode != null) {
            System.out.print(lastNode.value + "->");
            lastNode=lastNode.prev;

        }
        System.out.println("START");

    }

}
