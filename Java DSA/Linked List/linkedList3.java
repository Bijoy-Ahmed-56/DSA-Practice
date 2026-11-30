class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkList {
    Node head;

    void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void removeFirst() {
        if (head == null) {
            System.out.println("Linked list is empty ");
        } else {
            head = head.next;
        }

    }

    void removeLast() {
        Node temp = head;
        if (head == null) {
            System.out.println("Linked list is Empty ");
        } else if (head.next == null) {
            head = null;
        } else {
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("Linked list is Empty ");
        } else {
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }

    }
}

public class linkedList3 {
    public static void main(String[] args) {

        Node a = new Node(10);

        LinkList list = new LinkList();
        list.head = a;
        list.addLast(20);
        list.addFirst(30);
        list.addFirst(50);

        list.removeFirst();
        list.removeLast();
        list.display();

    }

}
