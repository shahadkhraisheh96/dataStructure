/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cdllstackdemo;

/**
 *
 * @author shaha
 */
public class Node {
   public int element;
   public Node prev;
   public Node next;
   public Node(int element){
       this.element=element;
       this.next=null;
       this.prev=null;
   }
}
