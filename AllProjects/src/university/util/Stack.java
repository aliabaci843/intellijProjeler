package university.util;

import java.util.LinkedList;

public class Stack<T> {
    private LinkedList<T> stack = new LinkedList<>();
    public void push(T item){
        stack.addFirst(item);}
    public T pop(){
        if(stack.isEmpty()) return null;
        return stack.removeFirst();}


    public boolean isEmpty(){
        return stack.isEmpty();};
}
