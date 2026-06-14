/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class node {
    
    public int iData;
    public node next;
    
    public node(int data){
        iData=data;
        next=null;
    
    }
    
    public void displayNode(){
        System.out.println("{"+iData+"}");
    }
    
}
