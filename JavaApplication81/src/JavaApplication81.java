
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

class Stack {
    int max;
    short[] arr;
    int top;
    Stack(int size) {
        max = size;
        arr = new short[max];
        top = -1;
    }
    boolean empty() {
        return top == -1;
    }
    boolean full() {
        return top == max - 1;

    }
    void push(short v) {
        arr[++top] = v;

    }
    short pop() {

        return arr[top--];

    }
    short peek() {
        return arr[top];
    }
    int size() {
        return top + 1;
    }
}



public class JavaApplication81 {

    public static void main(String[] args) {
        Gui gui = new Gui();
        gui.setTitle("Stack Simulation");
        gui.setSize(1020, 680);
        gui.getContentPane().setBackground(Color.gray);
        gui.setLocationRelativeTo(null);
        gui.setDefaultCloseOperation(EXIT_ON_CLOSE);
        gui.setVisible(true);
    }
}
