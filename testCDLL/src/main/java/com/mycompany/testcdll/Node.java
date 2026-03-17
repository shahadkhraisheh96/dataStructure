/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testcdll;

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
    public Node(int e){
        this.element=e;
      next=null;
       prev=null;        
    }
}
