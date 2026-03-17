/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testdll;

/**
 *
 * @author shaha
 */
public class DLL {
     DNode head;
    public DLL(){
        head=null;
    }
    public boolean isEmpty(){
        return head==null;
    }
    public DLL(int element){
        DNode n=new DNode(element);
         n.next=head;
            head.prev=n;
            head=n;
    }
   
    public void addFirst(int e){
        DNode n=new DNode(e);
        if(!isEmpty()){
            n.next=head;
            head.prev=n;
            head=n;
                    
        }else
            head=n;
    }
    public void addLast(int e){
        DNode n=new DNode(e);
        if(!isEmpty()){
            DNode ptr=head;
            while(ptr.next !=null)
                ptr=ptr.next;
            
            ptr.next=n;
            n.prev=ptr;
        }else
            head=n;
    }
    public void addIn(int x,int e){
        DNode n=new DNode(e);
        DNode ptr=head;
        while(ptr!=null){
            if(ptr.element==x)
                break;
            else
                ptr=ptr.next;
        }
        if(ptr==null)
            System.out.println("element x"+x+"not found");
        else{
            n.next=ptr.next;
            n.prev=ptr;
            ptr.next=n;
            n.next.prev=n;      
        }
    }
    public void delFirst(){
    if(!isEmpty()){
     head=head.next;
     head.prev=null;
    } else
         System.out.println("the list is Empty");
    
    }
    public void delLast(){
          if(isEmpty())
              System.out.println("the lis is Empty");
          else
          if(head.next==null)
              head=null;
          else{
              DNode ptr=head;
              while(ptr.next.next!=null)
                  ptr=ptr.next;
              
              ptr.next.prev=null;
              ptr.next=null;
                      
          }
    }
    public void delIn(int e){
        DNode pre=null;
        DNode carrent=head;
        while(carrent!=null){
            if(carrent.element==e)
                break;
            else{
                pre=carrent;
                carrent=carrent.next;
            }
        }
        if(carrent!=null){
            if(pre==null){
                head=head.next;
                head.prev=null;
            }else{
                pre.next=carrent.next;
                carrent.next.prev=pre;
            }
        }else 
            System.out.println("the list is Empty");
    }
      public void print(){
          DNode ptr=head;
          if(!isEmpty()){
          while(ptr !=null){
              System.out.println(ptr.element);
              ptr=ptr.next;
          }}
          else
              System.out.println("the list is Empty");
      }
        public int findMin(){
                DNode carrent=head;
                int min=carrent.element;
                while(carrent!=null){
                if(carrent.element<min)
                    min=carrent.next.element;
                carrent=carrent.next;
                
            }return min;
            }
       public int countNegative(){
           int sum=0;
           DNode ptr=head;
           while(ptr!=null){
               if(ptr.element<0)
                   sum=sum+ptr.element;
               ptr=ptr.next;
           }
           return sum;
       }
      public int lenght(){
          int size=0;
          DNode ptr=head;
          while(ptr!=null){
              size++;
              ptr=ptr.next;
          }return size;
      } 
}
