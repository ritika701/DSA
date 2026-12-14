import java.util.*;

public class Trie {
    //---------------------------------------20_Sept_2022-----------------------------------------------------------------------------
    /////////////////////Implement Trie (Prefix Tree)
    /////////////////////Design Add and Search Words Data Structure
    /////////////////////Map Sum Pairs

    //---------------------------------------21_Sept_2022-----------------------------------------------------------------------------
    /////////////////////Longest Word in Dictionary
    static class Node {
        boolean eow;
        Node[] arr = new Node[26];
    }
    
    static String res = "";
    public static String longestWord(String[] words) {
        Node root = new Node();
        
        for(String word: words){
            Node temp = root;
            for(char ch: word.toCharArray()){
                if(temp.arr[ch - 'a'] == null){
                    temp.arr[ch - 'a'] = new Node();
                }
                temp = temp.arr[ch - 'a'];
            }
            temp.eow = true;
        }
        
        helper(root, new StringBuilder());        
        return res;
    }
    
    static void helper(Node node, StringBuilder str){        
        if(str.length() > res.length()){
            res = str.toString();
        }
        
        for(char ch = 'a'; ch <= 'z'; ch++){
            Node child = node.arr[ch - 'a'];
            if(child != null && child.eow == true){
                str.append(ch);
                helper(child, str);
                str.deleteCharAt(str.length() - 1);
            }
        }
    }

    /////////////////////Replace Words
    public static String replaceWords(List<String> dictionary, String sentence) {
        Node root = new Node();
        
        for(String word: dictionary){
            Node temp = root;
            for(char ch: word.toCharArray()){
                if(temp.arr[ch - 'a'] == null){
                    temp.arr[ch - 'a'] = new Node();
                }
                temp = temp.arr[ch - 'a'];
            }
            temp.eow = true;
        }
        
        String[] words = sentence.split(" ");
        for(int i = 0; i < words.length; i++){
            String word = words[i];
            
            Node temp = root;
            for(int j = 0; j < word.length(); j++){
                char ch = word.charAt(j);
                if(temp.arr[ch - 'a'] != null){
                    temp = temp.arr[ch - 'a'];
                    if(temp.eow == true){
                        words[i] = word.substring(0, j + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        
        return String.join(" ", words);
    }

    /////////////////////Concatenated Words  -> TLE IN LEETCODE
    public static List<String> findAllConcatenatedWordsInADict(String[] words) {
        Node root = new Node();

        for(String word: words){
            Node temp = root;
            for(char ch: word.toCharArray()){
                if(temp.arr[ch - 'a'] == null){
                    temp.arr[ch - 'a'] = new Node();
                }
                temp = temp.arr[ch - 'a'];
            }
            temp.eow = true;
        }
        
        List<String> res = new ArrayList<>();
        for(String word: words){
            flag = false;
            wordBreak(word, 0, 0, root);
            if(flag == true){
                res.add(word);
            }
        }
        return res;
    }
    
    static boolean flag = false;
    static void wordBreak(String word, int j, int wsf, Node root){
        if(j == word.length()){
            if(wsf >= 2){
                flag = true;
            }
            return;
        }
        
        Node temp = root;
        for(int i = j; i < word.length(); i++){
            char ch = word.charAt(i);
            if(temp.arr[ch - 'a'] != null){
                temp = temp.arr[ch - 'a'];
                if(temp.eow == true){
                    wordBreak(word, i + 1, wsf + 1, root);
                    if(flag == true) return;
                }
            } else {
                return;
            }
        }
    }

    /////////////////////Word Search II
    // public List<String> findWords(char[][] board, String[] words) {}

    //---------------------------------------24_Sept_2022-----------------------------------------------------------------------------

    /////////////////////Maximum XOR of Two Numbers in an Array
    // public int findMaximumXOR(int[] nums) {    }

    /////////////////////Count Pairs With XOR in a Range
    static class XNode {
        XNode[] children = new XNode[2];
        int count = 0;
    }
    
    static void insert(int num){
        XNode temp = root;
        for(int i = 15; i >= 0; i--){
            int bit = (num & (1 << i)) == 0? 0: 1;
            if(temp.children[bit] == null){
                temp.children[bit] = new XNode();
            }
            temp = temp.children[bit];
            temp.count++;
        }
    }
    
    // counts the numbers x for which num xor x is less than k
    static int helper(int a, int k){
        int countSmaller = 0;
        
        XNode temp = root;
        for(int i = 15; i >= 0; i--){
            int kbit = (k & (1 << i)) == 0? 0: 1;
            int bit = (a & (1 << i)) == 0? 0: 1;
            int rbit = Math.abs(bit - 1);
            
            if(kbit == 1){
                if(temp.children[bit] != null){
                    countSmaller += temp.children[bit].count;
                }
                
                temp = temp.children[rbit];
            } else {
                temp = temp.children[bit];
            }
            
            if(temp == null){
                break;
            }
        }  
        
        return countSmaller;
    }
    
    static XNode root = new XNode();
    public static int countPairs(int[] nums, int low, int high) {
        int res = 0;
        
        for(int num: nums){
            res += helper(num, high + 1) - helper(num, low);
            insert(num);
        }
        
        return res;
    }

    


    public static void main(String[] args){
        // System.out.println(longestWord(new String[]{"a","banana","app","appl","ap","apply","apple"}));

        // String[] s = { "cat","bat","rat"};
        // ArrayList<String> al = new ArrayList<String>(Arrays.asList(s));
        // System.out.println(replaceWords(al, "the cattle was rattled by the battery"));

        // System.out.println(findAllConcatenatedWordsInADict(new String[]{"cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"}));

        // System.out.println(countPairs(new int[]{1,4,2,7}, 2, 6));



    }


    
}