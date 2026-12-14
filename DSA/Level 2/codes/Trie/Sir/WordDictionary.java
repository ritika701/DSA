/////////////////////Design Add and Search Words Data Structure
class WordDictionary {
    class Node {
        Node[] children = new Node[26];
        boolean eow = false;
    }
    
    Node root;

    public WordDictionary() {
        root = new Node();
    }
    
    public void addWord(String word) {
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
        return helper(word, 0, root);
    }
    
    boolean helper(String word, int i, Node node){
        if(i == word.length()){
            return node.eow;
        }
        
        char ch = word.charAt(i);
        if(ch != '.'){
            if(node.children[ch - 'a'] != null){
                return helper(word, i + 1, node.children[ch - 'a']);
            } else {
                return false;
            }
        } else {
            for(char nch = 'a'; nch <= 'z'; nch++){
                if(node.children[nch - 'a'] != null){
                    boolean found = helper(word, i + 1, node.children[nch - 'a']);
                    if(found){
                        return true;
                    }
                } 
            }
        }
        
        return false;
    }

    public static void main(String[] args){
        WordDictionary wordDictionary = new WordDictionary();
        wordDictionary.addWord("bad");
        wordDictionary.addWord("dad");
        wordDictionary.addWord("mad");
        System.out.println(wordDictionary.search("pad")); // return False
        System.out.println(wordDictionary.search("bad")); // return True
        System.out.println(wordDictionary.search(".ad")); // return True
        System.out.println(wordDictionary.search("b..")); // return True
    }
}
