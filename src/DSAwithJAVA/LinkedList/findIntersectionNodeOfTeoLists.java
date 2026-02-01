package DSAwithJAVA.LinkedList;

public class findIntersectionNodeOfTeoLists {
    public static Node find(Node head1,Node head2){
        Node temp1=head1;
        Node temp2=head2;
        int m=0;
        int n=0;
        while(temp1!=null){
           m++;
           temp1=temp1.next;
        }
        while(temp2!=null){
            n++;
            temp2=temp2.next;
        }
        for(int i=1;i<=Math.abs(m-n);i++){
            temp1=temp1.next;
        }
        while(temp1!=temp2){
           temp1=temp1.next;
           temp2=temp2.next;
        }
        return temp1;

    }
    public class Node{
        int data;
        Node next;
        Node(int value){
            data=value;
        }
    }

    public static void main(String[] args) {

    }
}
