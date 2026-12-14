import java.util.*;

public class NormalStack{
    public static class NS{
        int[] data;
        int tos;

        public NS(int cap){
            data = new int[cap];
            tos = -1;
        }

        int size(){
            return tos + 1;
        }

        void display(){
            for(int i = tos; i >= 0; i--){
                System.out.print(data[i] + " ");
            }
            System.out.println();   
        }

        void push(int val){
            if(tos == data.length-1){
                System.out.println("Stack overflow");
            }else{
                tos++;
                data[tos] = val;
            }
        }

        int pop(){
            if(tos == -1){
                System.out.println("Stack underflow");
                return -1;
            }else{
                int val = data[tos];
                tos--;
                return val;
            }
        }

        int top(){
            if(tos == -1){
                System.out.println("Stack underflow");
                return -1;
            }else{
                int val = data[tos];
                return val;
            }
        }
    }

    public static void main(String[] args){
        NS st = new NS(5);

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);

        st.display();

        System.out.println(st.size());

        while(st.size() > 0){
            System.out.println(st.top());
            st.pop();
        }
        System.out.println(st.pop());
        System.out.println(st.top());
    }
}