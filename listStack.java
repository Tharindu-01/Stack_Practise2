/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class listStack {
    
    public linkedList lst;
    
    public listStack(){
        lst = new linkedList();
    }
    
    public void push(int data){
        lst.insertFirst(data);
    }
    public int pop(){
        return lst.deleteFirst().iData;
    }
    public boolean isEmpty(){
        return lst.isEmpty();
    }
}
