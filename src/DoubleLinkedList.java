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

        //verifica se a lista tem elementos. Se nao, head e tail ficam com o valor do novo Nó
        if(isNull()){
            head = newNode;
            tail = newNode;
        }else{
            newNode.next = head; //aponta o novo Nó para o head
            head.prev = newNode; //aponta o head para o novo Nó
            head = newNode; //declara o novo Nó como o novo head
        }
        size++; //adiciona um valor na variavel size
    }

    public void insertTail(int data){
         Node newNode = new Node(data); //declara o newNode com o valor de data

         //verifica se a lista tem elementos. Se nao, head e tail ficam com o valor do novo Nó
         if(isNull()){
             head = newNode; 
             tail = newNode;
         }else{
             newNode.prev = tail; //aponta o novo Nó para a tail
             tail.next = newNode; //aponta o tail para o novo Nó
             tail = newNode; //declara o novo Nó como a nova tail
         }
         size++; //adiciona um valor na variavel size

    }
    public void removeHead(){
        //verifica se a lista é vazia. Se sim, printa que a lista é vazia e encerra o programa
        if (isNull()){
            System.out.println("a lista esta vazia");
            return;
        }

        //se head e tail for igual(so existir um elemento na lista), ele declara os dois como null
        if (head == tail){
            head = null;
            tail = null;
        }else{
          head = head.next; //declara o novo head sendo o valor anterior 
          head.prev = null; // declara o antigo head como null
        }
        size--; //remove um valor de size
    }
    public void removeTail(){
        //verifica se a lista é vazia. Se sim, printa que a lista é vazia e encerra o programa
        if (isNull()){
            System.out.println("a lista esta vazia");
            return;
        }
        //se head e tail for igual(so existir um elemento na lista), ele declara os dois como null
        if (head == tail){
            head = null;
            tail = null;
        }else{
            tail = tail.prev; //declara a nova tail sendo o proximo valor de tail  AT(head) = NT  ->  AT = NT(head)
            tail.next = null; //delara o antigo valor de tail como null (apaga o AT e sobra apenas o NT(head))
        }
        size--; //remove um valor de size
    }
    public boolean searc(int data){
        //teclara um node temporario com o mesmo valor de head
        Node temp = head;

        //percorre a lista ate temp for null(percorre a lista inteia)
        while (temp != null){
            //se o valor do temp for igua ao data inserido do metodo
            if (temp.data == data){
                System.out.println("----------------------");
                System.out.println("elemento encontrado: " + temp.data);
                return true; 

            }
            temp = temp.next; //atualiza o valor de temp para conseguir percorrer a lista inteira 
        }
        System.out.println("elemento nao encontrado");
        return false;//se nao tiver o elemento inserido no metodo, retorna false
    }



    public void printAtHead(){
        //se a lista for vazia ele acaba o programa
        if (isNull()){
            System.out.println("Lista vazia");
            return;
        }
        
        //teclara um node temporario com o mesmo valor de head
        Node temp = head;
        System.out.println("---------------------");
        System.out.println("Lista encadeada");

        //percorre a lista ate temp for null(percorre a lista inteia)
        while (temp != null){
            System.out.println(temp.data); //printa o valor de temp
            temp = temp.next; //atualiza o valor de temp para conseguir percorrer a lista inteira 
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
        Node newNode = new Node(data); //declara o valor de newNode com o valor inserido no metodo(data)

        newNode.next = current.next; //aponta o novo Nó para o mesmo que o Nó no qual queremos inserir no meio esta apontando
        newNode.prev = current; //aponta o novo Nó para o no no qual queremos inserir no meio 

        //verifica se o proximo Nó depois de curent é uma ponta
        if (current.next != null){
            current.next.prev = newNode; //Atualiza o ponteiro prev desse próximo nó para apontar para o newNode
        }
        current.next = newNode; //faz o current apontar para o novo Nó

    }
    public Node searchNode(int data){

        //declara uma variavel temporaria com o valo de head
        Node temp = head;

        //percorre a lista
        while (temp != null){
            //se o valor da variavel temp fo igual ao valor de data inserino no metodo, ele vai retornar o valor de temp
            if (temp.data == data){
                return temp; 

            }
            temp = temp.next; //atualiza a variavel temp para o proximo Nó
        }

        //se nao for encontrado, retorna null
        System.out.println("elemento nao inserido pois nao foi encontrado o no que seria inserido");
        return null;
    }

    public void removeInTheMiddle(Node current){
        if (isNull()){
            System.out.println("a lista esta vazia");
        }
        //se a lista tiver apenas um elemento ele vai deixar tanto head quanto tail null
        if (head == tail){
            head = null;
            tail = null;
        }else {
            //faz os valors do lado do current apontarem um pro outro excluindo o current
            current.prev.next = current.next; 
            current.next.prev = current.prev;
        }

    }
}

