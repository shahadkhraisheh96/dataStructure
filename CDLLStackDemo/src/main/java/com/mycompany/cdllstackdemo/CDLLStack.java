/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cdllstackdemo;

/**
 *
 * @author shaha
 */
public class CDLLStack {
    private Node top;
    public CDLLStack(){
        top=null;
    }
    public CDLLStack(int e){
        Node n=new Node(e);
        top=n;
        top.prev=n;
        top.next=n;
        
    }
    public boolean isEmpty(){
        return top==null;
    }
    public void push(int e){
        Node n=new Node(e);
        if(!isEmpty()){
            n.next=top;
            n.prev=top.prev;
            top.prev.next=n;
            top.prev=n;
            top=n;
        }else{
             top=n;
        top.prev=n;
        top.next=n;
        
        }
    }
    public int pop(){
        if(!isEmpty()){
            int temp=top.element;
              if(top.next==top){
                  top=null;}
              else{
            top.prev.next=top.next;
            top.next.prev=top.prev;
            top=top.next;}
            return temp;
        }else
            return -999;
    }
    public int peak(){
        if(!isEmpty())
            return top.element;
        else
            return -999;
    }
    public void print(){
      Node current=top;
      if(!isEmpty()){
          System.out.println("the stack element is :");
      do{
          System.out.println(current.element);
          current=current.next;
      }while(current!=top);
      }else{
          System.out.println("the Stack is Empty");
      }
    }
    
}
