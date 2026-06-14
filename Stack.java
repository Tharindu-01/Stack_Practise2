
import javax.xml.transform.sax.SAXTransformerFactory;

public class Stack {
    private int maxsize ;
    private int[] starray;
    private int top;

    public Stack(int maxsize) {
        this.maxsize = maxsize;
        starray = new int[maxsize];
        top = -1;
    }


public void push(int data){
    System.out.println("Pushing : "+data);
    starray[++top]=data;
}    

public int pop(){
    return starray[top--];
}

public int peek(){
    return starray[top];
}

public boolean isEmpty(){
    return (top==-1);
}
 
public boolean isFull(){
    return (top==(maxsize-1));
}
    
    
}
