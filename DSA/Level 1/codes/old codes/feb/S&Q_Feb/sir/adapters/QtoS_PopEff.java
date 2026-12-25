import java.io.*;
import java.util.*;

public class QtoS_PopEff {

    public static class QueueToStackAdapter {
        Queue<Integer> mainQ;
        Queue<Integer> helperQ;

        public QueueToStackAdapter() {
            mainQ = new ArrayDeque<>();
            helperQ = new ArrayDeque<>();
        }

        int size() {
            return mainQ.size();
        }

        void push(int val) {
            helperQ.add(val);

            while(mainQ.size() > 0){
                helperQ.add(mainQ.remove());
            }

            Queue<Integer> temp = mainQ;
            mainQ = helperQ;
            helperQ = temp;
        }

        int pop() {
            if(mainQ.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }
            return mainQ.remove();
        }

        int top() {
            if(mainQ.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }
            return mainQ.peek();
        }
    }

    public static void main(String[] args) throws Exception {
        QueueToStackAdapter q2s = new QueueToStackAdapter();

        q2s.push(10);
        q2s.push(20);
        q2s.push(30);
        q2s.push(40);

        while(q2s.size() > 0){
            System.out.println(q2s.top() + " " + q2s.size());
            q2s.pop();
        }

        System.out.println(q2s.top() + " " + q2s.size());
        System.out.println(q2s.pop() + " " + q2s.size());
    }
}