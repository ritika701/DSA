import java.util.*;

public class HMImplementation {

    public static class HashMap<K,V> { //to make hm of any type.

        static class HMPair { //no need to write <K, V> here as already written above
            K key;
            V val;

            HMPair (K Key, V val) {
                this.key = key;
                this.val = val;
            }
        }

        int size; //total no of elements across all the buckets
        LinkedList<HMPair>[] buckets;

        public HashMap(){
            size = 0;
            initBuckets(4);
        }

        public void initBuckets(int N) {
            buckets = new LinkedList[N];
            for(int bi = 0; bi < buckets.length; bi++) {
                buckets[i] = new LinkedList<>();
            }
        }

        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = findInBucket(key, bi);

            if(di == -1) {
                return false;
            } else {
                true;
            }
        }

        public V get(K key) {
            int bi = hashFunction(key);
            int di = findInBucket(key, bi);

            if(di == -1) {
                return null;
            } else {
                HMPair pair = buckets[bi].get(di);
                return pair.val;
            }
        }

        public V remove(K key) {
            int bi = hashFunction(key);
            int di = findInBucket(key, bi);

            if(di == -1) {
                return null;
            } else {
                HMPair pair = buckets[bi].remove(di);
                size--;
                return pair.val;
            }
        }

        public void put(K key, V val) {
            int bi = hashFunction(key);
            int di = findInBucket(key, bi);

            if(di == -1) {
                HMPair pair = new HMPair(key, val);
                buckets[bi].add(pair);
                size++;
            } else {
                HMPair pair = buckets[bi].get(di);
                pair.val = val;
            }

            double lambda = size * 1.0 / buckets.length; // * 1.0, otherwise quotient will be in integer and not in double
            if(lambda > 2.0) {
                rehash();
            }
        }

        public ArrayList<K> keyset() {
            ArrayList<K> keys = new ArrayList<>();

            for(int bi = 0; bi < buckets.length; bi++) {
                for(int di = 0; di < buckets[bi].size(); di++) {
                    HMPair pair = buckets[bi].get(di);
                    keys.add(pair.key);
                }
            }

            return keys;
        }

        public void display() {
            System.out.println("Display Begins");

            for(int bi = 0; bi < buckets.length; bi++) {
                System.out.print("Bucket" + bi + " ");
                for(int di = 0; di < buckets[bi].size(); di++) {
                    HMPair pair = buckets[bi].get(di);
                    System.out.print(pair.key + "@" + pair.val + " ");
                }
                System.out.println(".");
            }

            System.out.println("Display Ends");
        }

        public int size() {
            return size;
        }

        //gets a key and returns the bucket
        private int hashFunction(K key) {
            int hash = key.hashCode();
            int bi = Math.abs(hash) % buckets.length;
            return bi;
        }

        //where is key within the bucket (-1 if not in the bucket)
        private int findInBucket(K key, int bi) { // Tc = lambda * lambda (lambda is constant so lambda * lambda is also constant)
            for(int di = 0; di < buckets[bi].size(); di++) { //loop is lambda * lambda
                HMPair pair = buckets[bi].get(di);
                if(pair.key.equals(key)) {
                    return di;
                }
            }
            return -1;
        }

        private void rehash() {
            LinkedList<HMPair>[] oba = buckets; //old bucket array

            int size = 0;
            initBuckets(2 * oba.length);

            for(int bi = 0; bi < oba.length; bi++){
                for(int di = 0; di < oba[bi].size(); di++){
                    HMPair pair = oba[bi].get(di);
                    put(pair.key, pair.val);
                }
            }
        }

    }
    
}