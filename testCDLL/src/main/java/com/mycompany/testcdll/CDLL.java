/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcdll;

/**
 *
 * @author shaha
 */
public class CDLL {
    Node list=null;
    
    public CDLL(){
       list=null;
    }
    public CDLL(int e){
        Node n=new Node(e);
        list=n;
        n.next=list;
        n.prev=list;
       
    }
    public boolean isEmpty(){
        return list==null;
    }
    public void addFirst(int e){
        Node n=new Node(e);
       if(list==null){
        list=n;
           n.next=list;
        n.prev=list;
     
    }else{
        n.next=list.next;
        n.prev=list;
        list.next.prev=n;
        list.next=n;
      
        }
    }
    public void addLast(int e){
        Node n=new Node(e);
        if(!isEmpty()){
            n.next=list.next;
            n.prev=list;
            list.next.prev=n;
            list.next=n;
            list=n;
        }else{
        list=n;
            n.next=list;
        n.prev=list;
       
        }
    }
        public void addIn(int x,int e){
            Node ptr=list.next;
            Node n=new Node(e);
            if(list!=null){
            while(ptr!=list){
                if(ptr.element==x){
                 n.next=ptr.next;
                  n.prev=ptr;
                  ptr.next=n;
                  n.next.prev=n;
                  break;
                }
                ptr=ptr.next;
        } if(ptr.element==x)
            addLast(e);
        else
                System.out.println("the element not found");
            }else{
            list=n;
            n.next=list;
            n.prev=list;
            }
            
        }
 public void delFirst(){
    if(list!=null){
     if(list.next==list)
         list=null;
     else{
         list.next=list.next.next;
         list.next.prev=list;
     }
    }else
        System.out.println("the List is Empty");
        
}
public void delLast(){
    if(!isEmpty()){
        if(list.next==list)
            list=null;
        else{
            list.next.prev=list.prev;
            list.prev.next=list.next;
            list=list.prev;
        }
    }else
        System.out.println("the list is Empty");
}
public void delIn(int e){
    Node ptr=list.next;
    
    while(ptr!=null){
        if(list.element==e){
            delLast();
            break;
        }
        if(ptr.element==e){
            delFirst();
        break;}
        if(ptr.next.element==e){
            ptr.next=ptr.next.next;
            ptr.next.prev=ptr;
                  break;  }
        ptr=ptr.next;
        
    
    }}
    

public int length(){
    Node ptr=list.next;
    int size=1;
    while(ptr!=list){
        size++;
        ptr=ptr.next;
    }return size;
}

public void print(){
    Node ptr=list.next;
    if(!isEmpty()){
        System.out.println("the CDLL element is ");
    do{
        System.out.println(ptr.element);
        ptr=ptr.next;
    }while(ptr!=list.next);
    }else
        System.out.println("the CDLL is Empty");
}
}
