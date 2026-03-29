/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mylist;

import linkedlist.Node;

public class List {
    public Node head=null;
    public int size=0;

    public void insert_head(int insert_me){
        Node temp=new Node(insert_me);
        temp.next=head;
        head=temp;  
        size++;
        
    }
    public void insert(int before_me,int insert_me){
        Node new_node=new Node(insert_me);
        Node current=head;
        while(current.next!=null){
            if(current.data==before_me){
                new_node.next=current.next;
               current.next=new_node;
               size++;        
            }
        }  
    }
    public int get_back(){
        
        Node current=head;
        while(current.next!=null){
            current=current.next;
    
        }
        return current.data;
    }
    public void insert_back(int insert_me){
             Node new_node=new Node(insert_me);
        
                Node current=head;
          while(current.next!=null){
              current=current.next;
          }
          current.next=new_node;
          new_node.next=null;
          size++;
          
        
    }
    public void delete_last(){
        Node current=head;

        while(current.next.next!=null){
              current=current.next;
          }
        current.next=null;
        size--;
        
    }
    public void remove(int item){
        Node current=head;
        Node prev=null;
        if(head!=null && head.data==item){
            head=head.next;
            size--;
        }
        while(current.next!=null){
        
            
            if(current.data==item){
                prev.next=current.next;
                size--;
                break;
                
                
            }
            prev=current;
            current=current.next;
        }
        if(current.next==null&&current.data==item)
        {
            prev.next=null;
        }
            
            
        }
    public void display(){
        Node current=head;
        while(current!=null){
        System.out.println("->"+current.data);
        current=current.next;
        }
        
        
    }
    
    
    
}
