//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DoubleLinkedList list = new DoubleLinkedList();

        System.out.println(list.isNull());

        list.insertHead(10);
        list.insertHead(7);
        list.insertHead(6);
        list.insertTail(5);
        //list.removeHead();
        //list.removeTail();

        System.out.println("---------------------");

        System.out.println(list.head.data);
        System.out.println(list.tail.data);

        list.searc(10);
        list.printAtHead();
        System.out.println("o tamanho da lista é: [" + list.getSize() + "]");

        Node current = list.searchNode(7);
        list.insertInTheMiddle(current, 10);

        Node curRemove = list.searchNode(10);
        list.printAtHead();
        list.removeInTheMiddle(curRemove);
        list.printAtHead();


    }
}