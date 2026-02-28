public class DoubleLinkedList {

    Node head;
    Node tail;
    int size;

    public DoubleLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isNull(){
        return head == null;
    }

    public void insertHead(int data){
        Node newNode = new Node(data);

        if(isNull()){
            head = newNode;
            tail = newNode;
        }else{
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void insertTail(int data){
         Node newNode = new Node(data);

         if(isNull()){
             head = newNode;
             tail = newNode;
         }else{
             newNode.prev = tail;
             tail.next = newNode;
             tail = newNode;
         }
         size++;

    }
    public void removeHead(){
        if (isNull()){
            System.out.println("a lista esta vazia");
            return;
        }
        if (head == tail){
            head = null;
            tail = null;
        }else{
          head = head.next;
          head.prev = null;
        }
        size--;
    }
    public void removeTail(){
        if (isNull()){
            System.out.println("a lista esta vazia");
        }
        if (head == tail){
            head = null;
            tail = null;
        }else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }
    public boolean searc(int data){
        Node temp = head;

        while (temp != null){
            if (temp.data == data){
                System.out.println("----------------------");
                System.out.println("elemento encontrado: " + temp.data);
                return true;

            }
            temp = temp.next;
        }
        System.out.println("elemento nao encontrado");
        return false;
    }



    public void printAtHead(){
        if (isNull()){
            System.out.println("Lista vazia");
            return;
        }

        Node temp = head;
        System.out.println("---------------------");
        System.out.println("Lista encadeada");
        while (temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }


    }

    public void printAtTail(){
        if (isNull()){
            System.out.println("Lista vazia");
            return;
        }

        Node temp = tail;
        System.out.println("------------------------");
        System.out.println("Lista encadeada reversa");
        while (temp != null){
            System.out.println(temp.data);
            temp = temp.prev;
        }

    }

    public int getSize() {
        return size;
    }

    public void insertInTheMiddle(Node current, int data){
        Node newNode = new Node(data);

        newNode.next = current.next;
        newNode.prev = current;

        if (current.next != null){
            current.next.prev = newNode;
        }
        current.next = newNode;

    }
    public Node searchNode(int data){
        Node temp = head;

        while (temp != null){
            if (temp.data == data){
                return temp;

            }
            temp = temp.next;
        }
        System.out.println("elemento nao inserido pois nao foi encontrado o no que seria inserido");
        return null;
    }

    public void removeInTheMiddle(Node current){
        if (isNull()){
            System.out.println("a lista esta vazia");
        }
        if (head == tail){
            head = null;
            tail = null;
        }else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }

    }
}

