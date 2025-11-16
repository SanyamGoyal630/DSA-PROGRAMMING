public class Delectinginlinkedlist {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        public  void DeleteAt(int inx){
        Node temp=head;
        for(int i=1;i<inx;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
    }
}
