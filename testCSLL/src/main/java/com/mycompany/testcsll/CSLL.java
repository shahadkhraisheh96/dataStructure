/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcsll;

/**
 *
 * @author shaha
 */
public class CSLL {
     Node last;
    public CSLL(){
        last=null;
    }
    public boolean isEmpty(){
        return last==null;
    }
    public CSLL(int e){
        Node n=new Node(e);
       last=n;
       n.next=last;
    }
    public void addFirst(int e){
        Node n=new Node(e);
       n.next=last.next;
       last.next=n;
    }
    public void addLast(int e){
        Node n=new Node(e);
        n.next=last.next;
        last.next=n;
        last=n;
       
    }
    public void addIn(int x,int e){
        Node n=new Node(e);
        Node ptr=last.next;
        while(ptr !=last){
            if(ptr.element==x){
            n.next=ptr.next;
             ptr.next=n;
            break;
            }else
            ptr=ptr.next;
        
        if(last.element==x){
            addLast(e);}
        else{
            System.out.println("the element x = "+x+" not found");
  break;
        }}}
    public void delall(){
        last=null;
    }
    public void delLast(){
         Node prv=last.next;
     while(prv.next!=last){
         prv=prv.next;
     }
     prv.next=last.next;
    last=prv;
    }
    public void delFirst(){
        last.next=last.next.next;
    }
    public void delIn(int e){
      
        Node ptr=last.next;
        while(ptr!=last){
            if(ptr.element==e)
                delFirst();
            if(ptr.next.element==e)
                ptr.next=ptr.next.next;
            if(last.element==e)
                  delLast();
            
            ptr=ptr.next;
          
        }
        
                
        
    }
    public void print(){
        Node ptr=last.next;
        if(!isEmpty()){
            System.out.println("the elements is");
    do{
            System.out.println(ptr.element);
       ptr=ptr.next;
        
    }while(ptr!=last.next);}
        else
        System.out.println("the CSLL is Empty");
   
    }

}
