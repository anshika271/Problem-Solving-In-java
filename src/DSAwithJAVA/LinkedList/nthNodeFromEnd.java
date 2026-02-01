package DSAwithJAVA.LinkedList;

public class nthNodeFromEnd {
    public static Node nth(Node head,int x){  // first method to find the nth node
        int size=0;
        Node temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        temp=head;
        int a=size-x+1;
        for(int i=1;i<=a-1;i++){
            temp=temp.next;
        }
        return temp;
    }
    public static Node deleteNthFromEnd(Node head,int x){
        Node slow=head;
        Node fast=head;
        for(int i=1;i<=x;i++){
            fast=fast.next;
        }
        if(fast==null){
            head=head.next;
            return head;
        }
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static Node nth2(Node head,int x){
        Node slow=head;
        Node fast=head;
        for(int i=1;i<=x;i++){
            fast=fast.next;
        }
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        return slow;
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static void main(String[] args) {
Node a=new Node(100);
        Node b=new Node(13);
        Node c=new Node(4);
        Node d=new Node(5);
        Node e=new Node(12);
        Node f=new Node(10);
//        a.next=b;
//        a.next.next=c;
//        a.next.next.next=d;
//        a.next.next.next.next=e;
//        a.next.next.next.next.next=f;
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
//        Node temp=nth(a,2);
//        System.out.println(temp.data);
//        Node temp=nth2(a,2);
//        System.out.println(temp.data);
       Node temp= deleteNthFromEnd(a,4);
        display(temp);


    }
}
