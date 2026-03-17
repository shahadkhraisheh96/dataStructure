/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcdqll;

/**
 *
 * @author shaha
 */
public class CDQLL {
    private Node front;
    private Node rear;
    public CDQLL(){
        front=null;
        rear=null;
    }
    public boolean isEmpty(){
        return front==null;
    }
    public void enqueue(int e){
        Node n=new Node(e);
        if(!isEmpty()){
            rear.next=n;
            n.prev=rear;
            rear=n;
            rear.next=front;
            front.prev=rear;
        }else{
            front=n;
            rear=n;
        }}
public int dequeue(){
    if(isEmpty()){
        return -999;
    }else{
        int x=front.element;
        if(front==rear){
            front=null;
            rear=null;
        }else{
            front=front.next;
            front.prev=rear;
            rear.next=front;
            
        }
    return x;
}}
public void print(){
    if(!isEmpty()){
        Node current=front;
        do{
            System.out.println(current.element);
            current=current.next;
            
        }while(current!=front);
                
    }else{
        System.out.println("the queue is Empty");
    }
}

}
