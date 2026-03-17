/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.cdllstackdemo;

/**
 *
 * @author shaha
 */
public class CDLLStackDemo {

    public static void main(String[] args) {
       CDLLStack stack=new CDLLStack();
       stack.push(1);
       stack.push(2);
       stack.push(3);
       stack.push(4);
   System.out.println("element poped"+stack.pop());
   System.out.println("element peaked"+stack.peak());
       stack.print();
       
    }
}
