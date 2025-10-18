
import java.util.Arrays;
import java.util.EmptyStackException;

public class UsingArrayStack <X> {
    private static final int Initial_capacity=2;
    private int Top_elementcount;
    private X[] dataarray;

    //no argument constructure
    UsingArrayStack(){
        this(Initial_capacity);}

        //prametrized constructure
        UsingArrayStack(int startsize ){
        Top_elementcount=0;
        dataarray= (X[])  (new Object[startsize]);
        }

//return element size
    public int getElementCount() {
        return Top_elementcount;
    }

//push
public void addElement(X newItem) {
    if (getElementCount() == dataarray.length)
        increaseCapacity();
    dataarray[Top_elementcount] = newItem;
    Top_elementcount++;
}
//pop
public X removeElemen(){
        if (checkEmpty())
            throw new EmptyStackException();
        else {
            //top--
            Top_elementcount --;
            X removeditem = dataarray [ Top_elementcount];
             dataarray[Top_elementcount]=null;
             return removeditem;
        }
}

//check if its empty
    public boolean checkEmpty() {
        return Top_elementcount == 0;
    }
    //read top elements using peek
    public X viewtopelement(){
        if (checkEmpty())
            throw new EmptyStackException();
        return dataarray[Top_elementcount-1];



    }
    //expand the array
    public void increaseCapacity(){
        dataarray= Arrays.copyOf(dataarray,dataarray.length*2);
    }
    //display all elements
    public void printElements() {
        if (checkEmpty())
            throw new EmptyStackException();

        System.out.println("Items already in the stack:");
        for (int i = 0; i < Top_elementcount; i++)
            System.out.println(dataarray[i] + " ");
        System.out.println();
    }



//main

    public static void main(String[] args) {
        UsingArrayStack<String> myStack = new UsingArrayStack<>();
        // Push elements

        myStack.addElement("Aisha");
        myStack.addElement("ayaan");
        myStack.addElement("hodan");

  //dosplay stack
        System.out.println("after pushing 3 elements");
        myStack.printElements();

//peek top element
        System.out.println("top element " + myStack.viewtopelement());
 //pop element
        System.out.println("removed element" + myStack.removeElemen());

//display after pop
        System.out.println("after popping one element");
        myStack.printElements();

//size
        System.out.println("original size " + myStack.getElementCount());

    //check if its empty
        System.out.println("is stack empty " + myStack.checkEmpty());
    }}






