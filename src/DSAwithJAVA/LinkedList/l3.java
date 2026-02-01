package DSAwithJAVA.LinkedList;

public class l3 {
    public static class Node{
        int data;
        Node next;
        Node( int data){
           this.data=data;
        }
    }

    public static class LinkedList{
        Node head=null;
        Node tail=null;
       void insertAtEnd(int x){
           Node temp=new Node(x);
           if(head==null){
               head=temp;
           }
           else{
               tail.next=temp;

           }
           tail=temp;
       }

void display(){
           Node temp=head;
           while(temp!=null){
               System.out.print(temp.data+" ");
               temp=temp.next;
           }
    System.out.println();
}
void  insertAtBegining(int val){
           Node temp=new Node(val);
           if(head==null){
               head=temp;
               tail=temp;
           }
           else{
               temp.next=head;
               head=temp;
           }

}
void insertAtIndex(int index,int val){
           Node temp=head;
          Node t=new Node(val);
          for(int i=1;i<=index-1;i++){
              temp=temp.next;

          }
          t.next=temp.next;
          temp.next=t;
}
         int size(){
        Node temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
}
void returnValue(int index){
           Node temp=head;
           for(int i=1;i<=index;i++){
               temp=temp.next;
           }
    System.out.println(temp.data);
}
void deletionInLL(int index){
Node temp=head;
if(index==0){
    head=head.next;
    return;
}
for(int i=1;i<=index-1;i++){
    temp=temp.next;
}
temp.next=temp.next.next;
tail=temp;
}

    }
    public static void main(String[] args) {
LinkedList ll=new LinkedList();
ll.insertAtEnd(4);
ll.display();
ll.insertAtEnd(5);
ll.display();
ll.insertAtEnd(12);
ll.display();
ll.insertAtBegining(17);
ll.display();
ll.insertAtIndex(1,7);
ll.insertAtEnd(100); //17->7->4->5->12->100->null
        ll.display();
        System.out.println(ll.size());
        System.out.println(ll.tail.data);
        System.out.println(ll.head.data);
        ll.returnValue(1);
  ll.deletionInLL(5);

  ll.display();
        System.out.println(ll.tail.data);
        ll.deletionInLL(0);
        ll.display();

    }
}
