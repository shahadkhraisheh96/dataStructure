/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.testcsll;

/**
 *
 * @author shaha
 */
public class TestCSLL {

    public static void main(String[] args) {
         CSLL c=new CSLL(8);
        c.addLast(7);
        c.addFirst(2);
        c.addLast(1);
        c.addFirst(9);
        c.addIn(9, 5);
        c.delFirst();
        c.delLast();
        c.delIn(9);
        c.addIn(4, 99);
        c.print();
        c.delall();
        
    }
}
