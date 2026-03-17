/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.testdll;

/**
 *
 * @author shaha
 */
public class TestDLL {

    public static void main(String[] args) {
       DLL d=new DLL();
       d.addFirst(20);
       d.addFirst(30);
       d.addFirst(40);
       d.addLast(50);
       d.addLast(60);
       d.addIn(30, 70);
       d.delIn(50);
       d.delLast();
       d.delFirst();
       d.addLast(-88);
       d.addFirst(-99);
        System.out.println(d.findMin());
        System.out.println("ff"+d.countNegative());
       d.print();
    }
}
