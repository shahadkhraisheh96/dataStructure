/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcirlinkedlist;

/**
 *
 * @author shaha
 */
public class DNode {
    int element;
    DNode next;
    DNode prev;
    public DNode(){
        this.element=0;
        this.next=null;
        this.prev=null;
    }
     public DNode(int element){
        this.element=element;
        this.next=null;
        this.prev=null;
    }
      public DNode(int element,DNode N1,DNode N2){
        this.element=element;
        this.next=N2;
        this.prev=N2;
    }
     
    
}
