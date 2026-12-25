import java.io.*;
import java.util.*;

public class QtoS_PushEff {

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
            mainQ.add(val);
        }

        int pop() {
            if(mainQ.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }

            while(mainQ.size() > 1){
                helperQ.add(mainQ.remove());
            }

            int val = mainQ.remove();

            Queue<Integer> temp = mainQ;
            mainQ = helperQ;
            helperQ = temp;

            return val;
        }

        int top() {
            if(mainQ.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }

            while(mainQ.size() > 1){
                helperQ.add(mainQ.remove());
            }

            int val = mainQ.remove();
            helperQ.add(val);

            Queue<Integer> temp = mainQ;
            mainQ = helperQ;
            helperQ = temp;

            return val;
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