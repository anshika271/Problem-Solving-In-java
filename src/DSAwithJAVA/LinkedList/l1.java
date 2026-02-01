package DSAwithJAVA.LinkedList;

public class l1 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static Node returnNthNode(Node head,int index){
        Node temp=head;
        int count=1;

        while(temp!=null){
            if(count==index)
                return temp;
            count++;
            temp=temp.next;
        }
        return null;
    }

    public static void main(String[] args) {
Node a=new Node(3);
Node b=new Node(4);
Node c=new Node(5);
Node d=new Node(10);
//        System.out.println(a);
//        a.next=b; //means 3->4
//        System.out.println(a.next.data);
//        System.out.println(a.next);  //DSAwithJAVA.LinkedList.l1$Node@8efb846
//
//        System.out.println(b);//DSAwithJAVA.LinkedList.l1$Node@8efb846
//        System.out.println(a.data);
//        b.next=c;
//        c.next=d; //3->4->5->10  now created a linked list
//        a.next=b;
//        b.next=c;
//        c.next=d;
//        System.out.println(a.data);  //3
//        System.out.println(a.next.data);//4
//        System.out.println(a.next.next.data);//5
//        System.out.println(a.next.next.next.data);//10
        b.next=c;
        c.next=d; 
        a.next=b;
        b.next=c;
        c.next=d;
        Node temp=a;
//for(int i=1;i<5;i++){
//    System.out.println(temp.data);
//    temp=temp.next;
//}
        while(temp!=null){  // printing the list
            System.out.println(temp.data);
            temp=temp.next;
        }
       Node res=returnNthNode(a,2);
        System.out.println(res.data);

    }
}
