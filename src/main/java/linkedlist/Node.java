
package linkedlist;
 
public class Node {
   public int data;
   public Node next;
   public Node(int value){
        data=value;
        next=null;
       
    }
   public Node(int dataItem,Node NodeRef){
       
       data=dataItem;
       next=NodeRef;
       
   }
    
}
