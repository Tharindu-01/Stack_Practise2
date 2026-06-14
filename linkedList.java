/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class linkedList {
    
    private node first;
    
    public linkedList(){
        first = null;
    }
    
    public boolean isEmpty(){
        return(first==null);
    }
    
    public void insertFirst(int data){
        node newNode = new node(data);
        newNode.next=first;
        first=newNode;
    }
    
    public node deleteFirst(){
        if(isEmpty()){
            System.out.println("Empty List");
        }
        else{
            node temp=first;
            first=first.next;
            return temp;
        }
        return null;
    }
    
    public void displayList(){
        node currentNode = first;
        
        while(currentNode != null){
            currentNode.displayNode();
            currentNode = currentNode.next;
        }
    }
    
    public node find(int searchKey){
        if(isEmpty()){
            System.out.println("Empty List");
        }
        else{
            
            node currentNode = first;
            
            while(currentNode.iData != searchKey){
                if(currentNode.next == null){
                    return null;
                }
                else{
                    currentNode = currentNode.next;
                }
            }
            return currentNode;
            
        }
        return null;
    }
    
    public node delete(int value){
        if(isEmpty()){
            System.out.println("Empty List");
        }
        else{
            node currentNode = first;
            node previousNode = first;
            
            while(currentNode.iData != value && currentNode == null){
               
                    previousNode = currentNode;
                    currentNode = currentNode.next;
                
            }
            
            if(currentNode==first){
                first=first.next;
            }
            else{
                previousNode.next = currentNode.next;
            }
            return currentNode;
        }
        return null;
    }
}
