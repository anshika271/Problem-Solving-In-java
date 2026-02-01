package DSAwithJAVA.LinkedList;

public class l4 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(3);
        Node d=new Node(4);
        Node e=new Node(5);
        Node f=new Node(6);
        System.out.println(a);
        System.out.println(a.next);  //null
        a.next=b;
        System.out.println(a.next);//DSAwithJAVA.LinkedList.l4$Node@2a84aee7
        System.out.println(b);    //DSAwithJAVA.LinkedList.l4$Node@2a84aee7
        System.out.println(c);


    }
}
