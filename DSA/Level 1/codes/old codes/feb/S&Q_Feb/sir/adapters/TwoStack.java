import java.util.*;

public class TwoStack{
    public static class TS {
        int[] data;
        int tos1;
        int tos2;

        public TS(int cap) {
            // write your code here
            data = new int[cap];
            tos1 = -1;
            tos2 = data.length;
        }

        int size1() {
            // write your code here
            return tos1 + 1;
        }

        int size2() {
            // write your code here
            return data.length - tos2;
        }

        void push1(int val) {
            // write your code here
            if(tos1 == tos2 - 1){
                System.out.println("Stack overflow");
                return;
            }

            tos1++;
            data[tos1] = val;
        }

        void push2(int val) {
            // write your code here
            if(tos1 == tos2 - 1){
                System.out.println("Stack overflow");
                return;
            }

            tos2--;
            data[tos2] = val;
        }

        int pop1() {
            // write your code here
            if(tos1 == -1){
                System.out.println("Stack underflow");
                return -1;
            }

            int val = data[tos1];
            tos1--;
            return val;
        }

        int pop2() {
            // write your code here
            if(tos2 == data.length){
                System.out.println("Stack underflow");
                return -1;
            }

            int val = data[tos2];
            tos2++;
            return val;
        }

        int top1() {
            // write your code here
            if(tos1 == -1){
                System.out.println("Stack underflow");
                return -1;
            }

            return data[tos1];
        }

        int top2() {
            // write your code here
            if(tos2 == data.length){
                System.out.println("Stack underflow");
                return -1;
            }

            return data[tos2];
        }
    }

    public static void main(String[] args){
        TS two_st = new TS(5);
        two_st.push1(10);
        two_st.push1(20);
        two_st.push2(30);
        two_st.push2(40);
        two_st.push2(50);
        two_st.push1(60);

        System.out.println(two_st.top1());
        System.out.println(two_st.top2());

        System.out.println(two_st.pop1());
        System.out.println(two_st.pop2());

        System.out.println(two_st.size1());
        System.out.println(two_st.size2());
    }
}