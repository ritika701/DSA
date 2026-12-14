import java.util.*;

class AL {
    //------------------------------------------14 oct, 21--------------------------------------------------------------
    /////////////Remove Primes
    public static void removePrimes(ArrayList<Integer> al){
        for(int i = al.size() - 1; i >= 0; i--){
            int val = al.get(i);
            boolean isThisValPrime = isPrime(val);
            if(isThisValPrime == true){
                al.remove(i);
            }
        }
	}

    public static boolean isPrime(int num){
        boolean isPrime = true;

        for(int div = 2; div * div <= num; div++){
            if(num % div == 0){
                isPrime = false;
                break;
            }
        }

        return isPrime;
    }

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(3);
        al.add(12);
        al.add(13);
        al.add(15);
        System.out.println(al);
        removePrimes(al);
		System.out.println(al);
    }
}