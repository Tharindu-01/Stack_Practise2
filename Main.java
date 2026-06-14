/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
        int stackSize = 5;
        Stack st = new Stack(stackSize);
        System.out.println("Stack Full ..?"+st.isFull());
        System.out.println("Stac Empty...?"+st.isEmpty());
        
        st.push(10);
        st.push(20);
        st.push(30);
        
        System.out.println("Stack Full..? " +st.isFull());
        System.out.println("Stack Empty...?"+st.isEmpty());
        
        System.out.println("Stac Top: "+st.peek());
        
        st.push(40);
        st.push(50);
        
        System.out.println("Stack Full...?"+st.isFull());
        st.pop();
        
        System.out.println("Stack top: "+st.peek());
        
        st.pop();
        st.pop();
        System.out.println("Stack top: "+st.peek());
        
        listStack ls =new listStack();
        
        System.out.println("Stack Empty ? "+ls.isEmpty());
        
        ls.push(1);
        ls.push(2);
        ls.push(3);
        
        while(!ls.isEmpty()){
            System.out.println("Pop Stack: "+ls.pop());
        }
    }
}
