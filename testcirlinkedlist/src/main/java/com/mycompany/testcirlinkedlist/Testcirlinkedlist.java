/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.testcirlinkedlist;

/**
 *
 * @author shaha
 */
public class Testcirlinkedlist {

    public static void main(String[] args) {
         cirlinkedlist c=new  cirlinkedlist(8);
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
