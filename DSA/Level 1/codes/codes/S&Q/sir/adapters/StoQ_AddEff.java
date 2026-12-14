import java.util.*;

public class StoQ_AddEff {

    public static class StackToQueueAdapter {
        Stack<Integer> mainS;
        Stack<Integer> helperS;

        public StackToQueueAdapter() {
            mainS = new Stack<>();
            helperS = new Stack<>();
        }

        int size() {
            return mainS.size();
        }

        void add(int val) {
            mainS.push(val);
        }

        int remove() {
            if(mainS.size() == 0){
                System.out.println("Queue underflow");
                return -1;
            }
            while(mainS.size() > 1){
                helperS.push(mainS.pop());
            }

            int val = mainS.pop();

            while(helperS.size() > 0){
                mainS.push(helperS.pop());
            }

            return val;
        }

        int peek() {
            if(mainS.size() == 0){
                System.out.println("Queue underflow");
                return -1;
            }
            while(mainS.size() > 1){
                helperS.push(mainS.pop());
            }

            int val = mainS.pop();
            helperS.push(val);

            while(helperS.size() > 0){
                mainS.push(helperS.pop());
            }

            return val;
        }
    }

    public static void main(String[] args) throws Exception {
        StackToQueueAdapter s2q = new StackToQueueAdapter();

        s2q.add(10);
        s2q.add(20);
        s2q.add(30);
        s2q.add(40);

        while(s2q.size() > 0){
            System.out.println(s2q.peek());
            s2q.remove();
        }

        System.out.println(s2q.remove());
        System.out.println(s2q.peek());
    }
}