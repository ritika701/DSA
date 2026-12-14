class NormalQueue{
    public static class NQ{
        int[] data;
        int front;
        int size;

        public NQ(int cap){
            data = new int[cap];
            front = 0;
            size = 0;
        }

        int size(){
            return size;
        }

        void display(){
            for(int i = 0; i < size; i++){
                int idx = (front + i) % data.length;
                System.out.print(data[idx] + " ");
            }
            System.out.println();
        }

        void add(int val){
            if(size == data.length){
                System.out.println("Queue overflow");
            }else{
                int rear = (front + size) % data.length;
                data[rear] = val;
                size++;
            }
        }

        int remove(){
            if(size == 0){
                System.out.println("Queue underflow");
                return -1;
            }else{
                int val = data[front];
                front = (front + 1) % data.length;
                size--;
                return val;
            }
        }

        int peek(){
            if(size == 0){
                System.out.println("Queue underflow");
                return -1;
            }else{
                int val = data[front];
                return val;
            }
        }
    }

    public static void main(String[] args){
        NQ que = new NQ(5);

        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        que.add(60);

        que.display();

        while(que.size() > 0){
            System.out.println(que.peek());
            que.remove();
        }

        System.out.println(que.peek());
        System.out.println(que.remove());

        que.add(60);
        System.out.println(que.peek());
    }
}