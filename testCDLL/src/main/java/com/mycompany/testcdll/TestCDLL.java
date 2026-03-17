/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.testcdll;

/**
 *
 * @author shaha
 */
public class TestCDLL {

    public static void main(String[] args) {
       
        
      CDLL c=new CDLL(00);
    c.addFirst(10);
    c.addFirst(20);
    c.addLast(30);
    c.addLast(40);
    c.addFirst(50);
    c.delFirst();
    c.delIn(30);
    c.delLast();
    c.addIn(20, 25);
    c.print();
    System.out.println("length= "+c.length());
   
    }
}
