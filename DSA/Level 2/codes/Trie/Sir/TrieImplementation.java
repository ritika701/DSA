/////////////////////Implement Trie (Prefix Tree)
class TrieImplementation {
    class Node {
        Node[] children = new Node[26];
        boolean eow = false;
    }

    Node root;
    public TrieImplementation() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node temp = root;
        for(char ch: word.toCharArray()){
            if(temp.children[ch - 'a'] == null){
                temp.children[ch - 'a'] = new Node();
            }
            temp = temp.children[ch - 'a'];
        }
        
        temp.eow = true;
    }
    
    public boolean search(String word) {
        Node temp = root;
        for(char ch: word.toCharArray()){
            if(temp.children[ch - 'a'] == null){
                return false;
            }
            temp = temp.children[ch - 'a'];
        }
        
        return temp.eow;
    }
    
    public boolean startsWith(String prefix) {
        Node temp = root;
        for(char ch: prefix.toCharArray()){
            if(temp.children[ch - 'a'] == null){
                return false;
            }
            temp = temp.children[ch - 'a'];
        }
        
        return true;
    }

    public static void main(String[] args){
        TrieImplementation trie = new TrieImplementation();
        trie.insert("apple");
        System.out.println(trie.search("apple"));   // return True
        System.out.println(trie.search("app"));     // return False
        System.out.println(trie.startsWith("app")); // return True
        trie.insert("app");
        System.out.println(trie.search("app"));     // return True

    }
}