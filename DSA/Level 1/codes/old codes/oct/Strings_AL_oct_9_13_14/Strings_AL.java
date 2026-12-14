import java.util.*;
class Strings_AL{
    //------------------------------------------9 oct, 21--------------------------------------------------------------
    /////////////
    public static void intro(){
        String s1 = "hello";
        System.out.println(s1);

        for(int i=0;i<s1.length();i++){
            char ch = s1.charAt(i);
            System.out.println(ch);
        }

        s1 += " world";
        System.out.println(s1);

        System.out.println(10 + 20 + "hello" + 10 + 20);

        String s = "hello";
        System.out.println(s.substring(1,3));
        System.out.println(s.substring(0,4));
        System.out.println(s.substring(0,5));
        System.out.println(s.substring(0));
        System.out.println(s.substring(3));

        Scanner scn = new Scanner(System.in);
        String s2 = scn.nextLine();
        System.out.println(s2);

        String s3 = scn.next();
        System.out.println(s3);
    }

    /////////////print all substrings
    public static void printAllSubstrings(String s){
        for(int i = 0; i < s.length(); i++){
            for(int j = i+1; j <= s.length(); j++){
                System.out.print(s.substring(i,j) + " ");
            }
            System.out.println();
        }
    }


    /////////////printAllPalindromicSubstrings
    public static void printAllPalindromicSubstrings(String s){
        for(int i = 0; i < s.length(); i++){
            for(int j = i + 1; j <= s.length(); j++){
                String sub = s.substring(i, j);

                boolean isPalindrome = IsPalindrome(sub);
                if(isPalindrome == true){
                    System.out.println(sub);
                }
            }
        }
    }

    public static boolean IsPalindrome(String sub){
        boolean flag = true;

        int left = 0;
        int right = sub.length() - 1;
        while(left < right){
            char chleft = sub.charAt(left);
            char chright = sub.charAt(right);
            if(chleft != chright){
                flag = false;
                break;
            }

            left++;
            right--;
        }

        return flag;
    }

    /////////////string compression
    public static String compression1(String str){
		String ans = "";

        for(int i = 0; i < str.length() - 1; i++){
            if(str.charAt(i) == str.charAt(i + 1)){
                // nothing
            } else {
                ans += str.charAt(i);
            }
        }

        ans += str.charAt(str.length() - 1);

        return ans;
	}

	public static String compression2(String str){
		String ans = "";

        int c = 1;
        for(int i = 0; i < str.length() - 1; i++){
            if(str.charAt(i) == str.charAt(i + 1)){
                c++;
            } else {
                ans += str.charAt(i);
                if(c > 1){
                    ans += c;
                    c = 1;
                }
            }
        }

        ans += str.charAt(str.length() - 1);
        if(c > 1){
            ans += c;
        }

        return ans;
	}

    //------------------------------------------13 oct, 21--------------------------------------------------------------
    /////////////Toggle Case
    public static String toggleCase(String str){
        StringBuilder sb = new StringBuilder(str);

        for(int i = 0; i < sb.length(); i++){
            char ch = sb.charAt(i);

            if(ch >= 'A' && ch <= 'Z'){
                ch = (char)('a' + ch - 'A');
            } else {
                ch = (char)('A' + ch - 'a');
            }

            sb.setCharAt(i, ch);
        }

		return sb.toString();
	}

    //------------------------------------------14 oct, 21--------------------------------------------------------------
    /////////////String with Diff of every 2 consecutive char
    public static String asciiDiff(String str){
		StringBuilder sb = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            if(i == str.length() - 1){
                char chi = str.charAt(i);
                sb.append(chi);
            }
            else {
                char chi = str.charAt(i);
                char chip1 = str.charAt(i + 1);
                sb.append(chi);
                sb.append(chip1 - chi);
            }
        }

        return sb.toString();
	}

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

	

    public static void main(String[] args){
        // intro();
        // printAllSubstrings("abcd");
        // printAllPalindromicSubstrings("abcc");
        // System.out.println(compression1("aaabbcdddaaabbbfff"));
		// System.out.println(compression2("aaabbcdddaaabbbfff"));
        // System.out.println(toggleCase("pepCODinG"));
        // System.out.println(asciiDiff("acebfd"));

        ArrayList<Integer> al = new ArrayList<>();
        al.add(3);
        al.add(12);
        al.add(13);
        al.add(15);
        removePrimes(al);
		System.out.println(al);
    }
}