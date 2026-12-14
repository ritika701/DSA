public class TrieImplementation {
    class Node{
        boolean eow;
        Node[] children  = new Node[26];
    }

    Node root;

    public TrieImplementation() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node node = root;

        for(char ch : word.toCharArray()){
            if(node.children[ch - 'a'] == null){
                node.children[ch - 'a'] = new Node();
            }
            node = node.children[ch - 'a'];
        }

        node.eow = true;
    }
    
    public boolean search(String word) {
        Node node = root;

        for(char ch : word.toCharArray()){
            if(node.children[ch - 'a'] == null){
                return false;
            }else{
                node = node.children[ch - 'a'];
            }
        }

        if(node.eow == false) return false;
        else return true;
    }
    
    public boolean startsWith(String prefix) {
        Node node = root;

        for(char ch : prefix.toCharArray()){
            if(node.children[ch - 'a'] == null){
                return false;
            }else{
                node = node.children[ch - 'a'];
            }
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