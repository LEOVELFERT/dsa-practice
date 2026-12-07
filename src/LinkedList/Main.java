package LinkedList;

public class Main {
    public static void main(String[] args) {
        CustomLinkedList customLinkedList = new CustomLinkedList();
//        customLinkedList.addLast(1);
//        customLinkedList.addLast(2);
//        customLinkedList.addLast(3);

//        customLinkedList.addFirst(1);
//        customLinkedList.addLast(2);
//        customLinkedList.addLast(4);
//        customLinkedList.addLast(5);
//
//        customLinkedList.insert(3, 3);
//        customLinkedList.display();
//        customLinkedList.deleteFirst();
//        customLinkedList.display();
//        System.out.println(customLinkedList.getSize());
//        customLinkedList.deleteLast();
//        customLinkedList.display();
//        customLinkedList.delete(0);
//        customLinkedList.display();



        //Doubly LInked List Demo
        CustomDoublyLinkedList dll=new CustomDoublyLinkedList();
        dll.addFirst(1);
        dll.addFirst(2);
        dll.addFirst(3);
        dll.addFirst(134);

        dll.display();
    }
}
