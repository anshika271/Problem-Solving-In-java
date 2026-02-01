package DSAwithJAVA.LinkedList;

public class l2 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void insertAtEnd(Node head,int val){
        Node temp=head;
        Node t=new Node(val);
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=t;
        t.next=null;
    }
    public static int length(Node temp){
       int count=0;
        while(temp!=null){
           count++;
           temp=temp.next;
        }
        return count;
    }
    public static void display(Node head){

        while(head!=null){
            System.out.print(head.data+" ");
            head=head.next;

        }

    }

    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(3);
        Node d=new Node(4);
        a.next=b;
        b.next=c;
        c.next=d;
        
        System.out.println(length(a));
        insertAtEnd(a,87);
        display(a);


    }
}
