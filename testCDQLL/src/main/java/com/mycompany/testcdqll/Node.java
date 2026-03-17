/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcdqll;

/**
 *
 * @author shaha
 */
public class Node {
    int element;
    Node next;
    Node prev;
      public Node(){
        this.element=0;
        this.next=null;
        this.prev=null;
    }
     public Node(int element){
        this.element=element;
        this.next=null;
        this.prev=null;
    }
      public Node(int element,Node N1,Node N2){
        this.element=element;
        this.next=N2;
        this.prev=N2;
    }
}
